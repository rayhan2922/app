package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.example.R
import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahLetter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale
import java.util.UUID

/**
 * Centralized offline-first audio manager for CERIA ISLAMI.
 *
 * Guarantees:
 * - Only ONE audio plays at a time (previous MediaPlayer or TTS is stopped before new playback).
 * - Full playback controls: play, replay, pause, resume, stop, volume slider (0–100%), and mute.
 * - Volume & mute preferences persist locally via SharedPreferences.
 * - Priority 1: bundled raw resource (`R.raw.bu_guru_salma`) for Bu Guru Salma's greeting (never TTS).
 * - Priority 2: bundled local recordings under `app/src/main/assets/audio/...(mp3|m4a|ogg|wav)`.
 * - Priority 3: highest-quality offline voice matching the requested language (Arabic/English/Indonesian)
 *   only when `allowTtsFallback == true`, flagged clearly in `AudioPlaybackUiState`.
 */
class CeriaAudioManager(context: Context) {
    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val systemAudioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    private val _uiState = MutableStateFlow(
        AudioPlaybackUiState(
            volume = prefs.getFloat(KEY_VOLUME, 1.0f).coerceIn(0f, 1f),
            isMuted = prefs.getBoolean(KEY_MUTED, false),
        ),
    )
    val uiState: StateFlow<AudioPlaybackUiState> = _uiState.asStateFlow()

    private val _status = MutableStateFlow(AudioStatus.INITIALIZING)
    val status: StateFlow<AudioStatus> = _status.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isSalmaGreetingPlaying = MutableStateFlow(false)
    val isSalmaGreetingPlaying: StateFlow<Boolean> = _isSalmaGreetingPlaying.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private var mediaPlayerPaused = false
    private var tts: TextToSpeech? = null
    private var lastRequest: AudioRequest? = null
    private var currentActiveBatchId: String = ""
    private val rawResCache = mutableMapOf<String, Int>()

    private var arabicLocale: Locale? = null
    private var indonesianLocale: Locale? = null
    private var englishLocale: Locale? = null
    private var bestArabicVoice: Voice? = null
    private var bestIndonesianVoice: Voice? = null
    private var bestEnglishVoice: Voice? = null

    private var focusRequest: AudioFocusRequest? = null
    private val audioFocusListener = AudioManager.OnAudioFocusChangeListener { change ->
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS, AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> pause()
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> applyCurrentVolumeToPlayer(duckFactor = 0.35f)
            AudioManager.AUDIOFOCUS_GAIN -> applyCurrentVolumeToPlayer(duckFactor = 1.0f)
        }
    }

    init {
        initTtsEngine()
    }

    private fun initTtsEngine() {
        try {
            tts = TextToSpeech(appContext) { initStatus ->
                if (initStatus == TextToSpeech.SUCCESS) {
                    configureLanguagesAndVoices()
                } else {
                    _status.value = AudioStatus.UNAVAILABLE
                    _uiState.update {
                        it.copy(
                            status = AudioStatus.UNAVAILABLE,
                            activeSourceMode = if (it.isCurrentRecorded) it.activeSourceMode else AudioSourceMode.UNAVAILABLE,
                        )
                    }
                }
            }
            tts?.setOnUtteranceProgressListener(
                object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        if (utteranceId != null && utteranceId.startsWith(currentActiveBatchId)) {
                            _isSpeaking.value = true
                            _uiState.update { it.copy(playbackState = PlaybackState.PLAYING) }
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId != null &&
                            utteranceId.startsWith(currentActiveBatchId) &&
                            utteranceId.endsWith("_last")
                        ) {
                            abandonAudioFocus()
                            _isSpeaking.value = false
                            _isSalmaGreetingPlaying.value = false
                            _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
                        }
                    }

                    @Deprecated("Deprecated in API 21")
                    override fun onError(utteranceId: String?) {
                        if (utteranceId == null || utteranceId.startsWith(currentActiveBatchId)) {
                            abandonAudioFocus()
                            _isSpeaking.value = false
                            _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        if (utteranceId == null || utteranceId.startsWith(currentActiveBatchId)) {
                            abandonAudioFocus()
                            _isSpeaking.value = false
                            _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
                        }
                    }
                },
            )
        } catch (_: Exception) {
            _status.value = AudioStatus.UNAVAILABLE
            _uiState.update { it.copy(status = AudioStatus.UNAVAILABLE, activeSourceMode = AudioSourceMode.UNAVAILABLE) }
        }
    }

    private fun configureLanguagesAndVoices() {
        val engine = tts ?: return

        arabicLocale = listOf(
            Locale.forLanguageTag("ar-SA"),
            Locale.forLanguageTag("ar"),
        ).firstOrNull { isLanguageSupported(engine, it) }

        indonesianLocale = listOf(
            Locale.forLanguageTag("id-ID"),
            Locale.forLanguageTag("id"),
        ).firstOrNull { isLanguageSupported(engine, it) }

        englishLocale = listOf(
            Locale.forLanguageTag("en-US"),
            Locale.forLanguageTag("en-GB"),
            Locale.forLanguageTag("en"),
        ).firstOrNull { isLanguageSupported(engine, it) }

        bestIndonesianVoice = pickBestNaturalFemaleVoice(engine, "id")
        bestArabicVoice = pickBestNaturalFemaleVoice(engine, "ar")
        bestEnglishVoice = pickBestNaturalFemaleVoice(engine, "en")

        val hasHighQualityFemale = listOfNotNull(bestIndonesianVoice, bestArabicVoice).any { v ->
            v.quality >= Voice.QUALITY_HIGH
        }
        val detectedMode = if (hasHighQualityFemale) AudioSourceMode.NEURAL_FEMALE_TTS else AudioSourceMode.DEVICE_TTS

        val nextStatus = when {
            arabicLocale != null -> {
                engine.language = arabicLocale
                AudioStatus.READY_ARABIC
            }
            indonesianLocale != null -> {
                engine.language = indonesianLocale
                AudioStatus.READY_INDONESIAN
            }
            else -> {
                val defaultLang = engine.voice?.locale ?: Locale.getDefault()
                if (isLanguageSupported(engine, defaultLang)) AudioStatus.READY_INDONESIAN else AudioStatus.UNAVAILABLE
            }
        }
        _status.value = nextStatus
        _uiState.update {
            it.copy(
                status = nextStatus,
                activeSourceMode = if (it.isCurrentRecorded) AudioSourceMode.RECORDED_LOCAL else detectedMode,
            )
        }
    }

    private fun pickBestNaturalFemaleVoice(engine: TextToSpeech, languageCode: String): Voice? {
        return try {
            val candidates = engine.voices?.filter { voice ->
                voice.locale.language.equals(languageCode, ignoreCase = true)
            }.orEmpty()
            if (candidates.isEmpty()) return null

            candidates.maxByOrNull { voice ->
                var score = voice.quality
                val name = voice.name.lowercase(Locale.US)
                if (name.contains("neural") || name.contains("wavenet") || name.contains("natural") || name.contains("studio")) {
                    score += 400
                }
                if (name.contains("female") || name.contains("gadis") || name.contains("idf") || name.contains("ide") || name.contains("-a-") || name.contains("-c-")) {
                    score += 250
                }
                if (name.contains("male") && !name.contains("female")) {
                    score -= 220
                }
                if (!voice.isNetworkConnectionRequired) {
                    score += 120
                }
                score
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun isLanguageSupported(engine: TextToSpeech, locale: Locale): Boolean {
        return try {
            val result = engine.isLanguageAvailable(locale)
            result == TextToSpeech.LANG_AVAILABLE ||
                result == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                result == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE
        } catch (_: Exception) {
            false
        }
    }

    // ── Public Centralized Playback API ──

    fun play(request: AudioRequest): Boolean {
        lastRequest = request
        stopAllPlaybackInternal(clearGreetingFlag = true)
        requestAudioFocus()

        // 1. Direct raw resource (e.g., res/raw/bu_guru_salma.mp3)
        if (request.rawResId != null) {
            val played = playRawResourceInternal(request.rawResId, request)
            if (played) return true
            if (!request.allowTtsFallback) {
                abandonAudioFocus()
                updateIdleMetadata(request, recorded = false, fallback = false)
                return false
            }
        }

        // 2. Explicit local asset key — also checks matching res/raw/<name>.mp3
        if (request.assetPathWithoutExt != null) {
            if (request.assetPathWithoutExt == AudioCatalog.SALMA_GREETING_KEY) {
                val played = playRawResourceInternal(R.raw.bu_guru_salma, request)
                if (played || !request.allowTtsFallback) return played
            } else {
                val rawName = AudioCatalog.rawResourceNameForKey(request.assetPathWithoutExt)
                if (rawName != null) {
                    val resId = resolveRawResIdByName(rawName)
                    if (resId != 0 && playRawResourceInternal(resId, request)) {
                        return true
                    }
                }
                if (tryPlayLocalAssetInternal(request.assetPathWithoutExt, request)) {
                    return true
                }
            }
        }

        // 3. Phrase-matched distinct Bu Guru Salma clip (checks res/raw/ then assets/audio/)
        if (request.lang == SpeechLang.INDONESIAN) {
            val phrasePath = AudioCatalog.knownSalmaPhrasePath(request.text)
            if (phrasePath != null && phrasePath != AudioCatalog.SALMA_GREETING_KEY) {
                val rawName = AudioCatalog.rawResourceNameForKey(phrasePath)
                if (rawName != null) {
                    val resId = resolveRawResIdByName(rawName)
                    if (resId != 0 && playRawResourceInternal(resId, request)) {
                        return true
                    }
                }
                if (tryPlayLocalAssetInternal(phrasePath, request)) {
                    return true
                }
            }
        }

        // 4. Offline voice fallback (never used when allowTtsFallback == false)
        if (!request.allowTtsFallback) {
            abandonAudioFocus()
            return false
        }

        return speakExpressiveTtsInternal(request)
    }

    /**
     * Plays a recorded Bu Guru Salma clip from `res/raw/` (or `assets/audio/`) ONLY if the file
     * is bundled in the APK. Never triggers robotic TTS fallback when absent.
     */
    fun playRecordedIfAvailable(
        assetKey: String,
        label: String,
        moduleId: String,
        category: AudioCategory = AudioCategory.INSTRUCTION,
    ): Boolean {
        val rawName = AudioCatalog.rawResourceNameForKey(assetKey)
        val hasRaw = rawName != null && resolveRawResIdByName(rawName) != 0
        if (!hasRaw && !hasLocalAsset(assetKey)) return false
        return play(
            AudioRequest(
                key = assetKey,
                label = label,
                moduleId = moduleId,
                text = label,
                lang = SpeechLang.INDONESIAN,
                category = category,
                assetPathWithoutExt = assetKey,
                allowTtsFallback = false,
            ),
        )
    }

    fun playGameIntroIfAvailable(gameId: String, gameTitle: String): Boolean {
        val key = AudioCatalog.gameIntroKey(gameId) ?: return false
        return playRecordedIfAvailable(
            assetKey = key,
            label = "Pengantar $gameTitle",
            moduleId = "game",
            category = AudioCategory.INSTRUCTION,
        )
    }

    private fun resolveRawResIdByName(rawName: String): Int {
        val clean = rawName.lowercase(Locale.US).replace(Regex("[^a-z0-9_]"), "")
        if (clean.isEmpty()) return 0
        return rawResCache.getOrPut(clean) {
            try {
                appContext.resources.getIdentifier(clean, "raw", appContext.packageName)
            } catch (_: Exception) {
                0
            }
        }
    }

    private fun hasLocalAsset(assetPathWithoutExt: String): Boolean {
        return AudioCatalog.supportedExtensions.any { ext ->
            try {
                appContext.assets.openFd("$assetPathWithoutExt.$ext").use { true }
            } catch (_: Exception) {
                false
            }
        }
    }

    fun playSalmaGreeting(): Boolean = play(
        AudioRequest(
            key = AudioCatalog.SALMA_GREETING_KEY,
            label = "Sapaan Bu Guru Salma",
            moduleId = "home",
            text = "Sapaan Bu Guru Salma",
            lang = SpeechLang.INDONESIAN,
            category = AudioCategory.GREETING,
            rawResId = R.raw.bu_guru_salma,
            allowTtsFallback = false,
        ),
    )

    fun toggleSalmaGreeting() {
        val state = _uiState.value
        if (state.isSalmaGreetingPlaying) {
            stop()
        } else if (state.isPaused && state.activeKey == AudioCatalog.SALMA_GREETING_KEY) {
            resume()
        } else {
            playSalmaGreeting()
        }
    }

    fun playHijaiyahLetter(letter: HijaiyahLetter, harakat: HarakatType) {
        val assetPath = AudioCatalog.hijaiyahPath(letter, harakat)
        val (speechText, lang) = if (arabicLocale != null) {
            letter.speechArabic(harakat) to SpeechLang.ARABIC
        } else {
            letter.speechIndonesian(harakat) to SpeechLang.INDONESIAN
        }
        play(
            AudioRequest(
                key = assetPath,
                label = "Hijaiyah ${letter.name} (${harakat.label})",
                moduleId = "hijaiyah",
                text = speechText,
                lang = lang,
                category = AudioCategory.PRAYER_ARABIC,
                assetPathWithoutExt = assetPath,
                allowTtsFallback = true,
            ),
        )
    }

    fun playModuleGuide(moduleId: String, label: String, guideAssetKey: String, text: String) {
        play(
            AudioRequest(
                key = guideAssetKey,
                label = label,
                moduleId = moduleId,
                text = text,
                lang = SpeechLang.INDONESIAN,
                category = if (moduleId == "rapor") AudioCategory.REPORT else AudioCategory.INSTRUCTION,
                assetPathWithoutExt = guideAssetKey,
                allowTtsFallback = true,
            ),
        )
    }

    fun playItem(
        moduleId: String,
        itemId: String,
        label: String,
        text: String,
        lang: SpeechLang = SpeechLang.INDONESIAN,
        category: AudioCategory = when (lang) {
            SpeechLang.ARABIC -> AudioCategory.PRAYER_ARABIC
            SpeechLang.ENGLISH -> AudioCategory.ENGLISH
            SpeechLang.INDONESIAN -> AudioCategory.LEARNING_ITEM
        },
    ) {
        val assetPath = AudioCatalog.itemPath(moduleId, itemId, lang)
        play(
            AudioRequest(
                key = assetPath ?: "$moduleId:$itemId:${lang.name}",
                label = label,
                moduleId = moduleId,
                text = text,
                lang = lang,
                category = category,
                assetPathWithoutExt = assetPath,
                allowTtsFallback = true,
            ),
        )
    }

    fun playFeedback(text: String, moduleId: String = "game", isPraise: Boolean = true) {
        val phraseKey = AudioCatalog.knownSalmaPhrasePath(text)
        play(
            AudioRequest(
                key = phraseKey ?: "${moduleId}_feedback_${text.hashCode()}",
                label = if (isPraise) "Apresiasi Bu Guru Salma" else "Semangat Bu Guru Salma",
                moduleId = moduleId,
                text = text,
                lang = SpeechLang.INDONESIAN,
                category = if (isPraise) AudioCategory.PRAISE else AudioCategory.MOTIVATION,
                assetPathWithoutExt = phraseKey,
                allowTtsFallback = true,
            ),
        )
    }

    fun speak(text: String, lang: SpeechLang, label: String = "Suara Pembelajaran", moduleId: String = "general") {
        val phraseKey = if (lang == SpeechLang.INDONESIAN) AudioCatalog.knownSalmaPhrasePath(text) else null
        play(
            AudioRequest(
                key = phraseKey ?: "${moduleId}_${text.hashCode()}_${lang.name}",
                label = label,
                moduleId = moduleId,
                text = text,
                lang = lang,
                category = when (lang) {
                    SpeechLang.ARABIC -> AudioCategory.PRAYER_ARABIC
                    SpeechLang.ENGLISH -> AudioCategory.ENGLISH
                    SpeechLang.INDONESIAN -> AudioCategory.INSTRUCTION
                },
                assetPathWithoutExt = phraseKey,
                allowTtsFallback = true,
            ),
        )
    }

    fun replay() {
        val req = lastRequest ?: run {
            playSalmaGreeting()
            return
        }
        play(req)
    }

    fun pause() {
        val mp = mediaPlayer
        if (mp != null && _uiState.value.playbackState == PlaybackState.PLAYING) {
            try {
                if (mp.isPlaying) {
                    mp.pause()
                    mediaPlayerPaused = true
                    _isSpeaking.value = false
                    _isSalmaGreetingPlaying.value = false
                    _uiState.update { it.copy(playbackState = PlaybackState.PAUSED) }
                    return
                }
            } catch (_: Exception) {
                // Fall through to stop
            }
        }
        if (_uiState.value.playbackState == PlaybackState.PLAYING) {
            currentActiveBatchId = ""
            try {
                tts?.stop()
            } catch (_: Exception) {
                // Ignore
            }
            _isSpeaking.value = false
            _isSalmaGreetingPlaying.value = false
            _uiState.update { it.copy(playbackState = PlaybackState.PAUSED) }
        }
    }

    fun resume() {
        val mp = mediaPlayer
        if (mp != null && mediaPlayerPaused) {
            try {
                requestAudioFocus()
                applyCurrentVolumeToPlayer()
                mp.start()
                mediaPlayerPaused = false
                val isSalma = _uiState.value.activeKey == AudioCatalog.SALMA_GREETING_KEY
                _isSpeaking.value = true
                _isSalmaGreetingPlaying.value = isSalma
                _uiState.update { it.copy(playbackState = PlaybackState.PLAYING) }
                return
            } catch (_: Exception) {
                // Replay from start if MediaPlayer became invalid
            }
        }
        replay()
    }

    fun togglePlayPause() {
        when (_uiState.value.playbackState) {
            PlaybackState.PLAYING -> pause()
            PlaybackState.PAUSED -> resume()
            PlaybackState.IDLE -> replay()
        }
    }

    fun stop() {
        stopAllPlaybackInternal(clearGreetingFlag = true)
        abandonAudioFocus()
        _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
    }

    fun setVolume(volume: Float) {
        val clamped = volume.coerceIn(0f, 1f)
        val nextMuted = if (clamped == 0f) true else false
        prefs.edit()
            .putFloat(KEY_VOLUME, clamped)
            .putBoolean(KEY_MUTED, nextMuted)
            .apply()
        _uiState.update { it.copy(volume = clamped, isMuted = nextMuted) }
        applyCurrentVolumeToPlayer()
    }

    fun toggleMute() {
        val nextMuted = !_uiState.value.isMuted
        prefs.edit().putBoolean(KEY_MUTED, nextMuted).apply()
        _uiState.update { it.copy(isMuted = nextMuted) }
        applyCurrentVolumeToPlayer()
    }

    fun release() {
        stopAllPlaybackInternal(clearGreetingFlag = true)
        abandonAudioFocus()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
            // Safe cleanup
        } finally {
            tts = null
        }
    }

    // ── Internal Playback Helpers ──

    private fun playRawResourceInternal(rawResId: Int, request: AudioRequest): Boolean {
        var localPlayer: MediaPlayer? = null
        return try {
            val afd = try {
                appContext.resources.openRawResourceFd(rawResId)
            } catch (_: Exception) {
                null
            }
            val player: MediaPlayer
            if (afd != null) {
                player = MediaPlayer()
                localPlayer = player
                try {
                    player.setAudioAttributes(buildSpeechAudioAttributes())
                    player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                } finally {
                    afd.close()
                }
                player.prepare()
            } else {
                player = MediaPlayer.create(appContext, rawResId) ?: return false
                localPlayer = player
            }
            attachMediaPlayerListeners(player)
            val vol = _uiState.value.effectiveVolume
            player.setVolume(vol, vol)
            player.start()
            mediaPlayer = player
            localPlayer = null
            mediaPlayerPaused = false
            markPlayingMetadata(request, AudioSourceMode.RECORDED_LOCAL, recorded = true, fallback = false)
            true
        } catch (_: Exception) {
            safeRelease(localPlayer)
            releaseMediaPlayerOnly()
            false
        }
    }

    private fun tryPlayLocalAssetInternal(assetPathWithoutExt: String, request: AudioRequest): Boolean {
        for (ext in AudioCatalog.supportedExtensions) {
            val fullPath = "$assetPathWithoutExt.$ext"
            val afd = try {
                appContext.assets.openFd(fullPath)
            } catch (_: Exception) {
                continue
            }
            var localPlayer: MediaPlayer? = null
            try {
                val player = MediaPlayer()
                localPlayer = player
                try {
                    player.setAudioAttributes(buildSpeechAudioAttributes())
                    player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                } finally {
                    afd.close()
                }
                attachMediaPlayerListeners(player)
                player.prepare()
                val vol = _uiState.value.effectiveVolume
                player.setVolume(vol, vol)
                player.start()
                mediaPlayer = player
                localPlayer = null
                mediaPlayerPaused = false
                markPlayingMetadata(request, AudioSourceMode.RECORDED_LOCAL, recorded = true, fallback = false)
                return true
            } catch (_: Exception) {
                safeRelease(localPlayer)
                releaseMediaPlayerOnly()
            }
        }
        return false
    }

    private fun speakExpressiveTtsInternal(request: AudioRequest): Boolean {
        val engine = tts ?: run {
            updateIdleMetadata(request, recorded = false, fallback = true)
            return false
        }
        val statusNow = _status.value
        if (statusNow == AudioStatus.UNAVAILABLE || statusNow == AudioStatus.INITIALIZING) {
            updateIdleMetadata(request, recorded = false, fallback = true)
            return false
        }

        val chunks = AudioCatalog.splitIntoExpressiveChunks(request.text, request.lang)
        if (chunks.isEmpty()) return false

        val (locale, voice, rate, pitch) = when (request.lang) {
            SpeechLang.ARABIC -> Quad(
                arabicLocale ?: indonesianLocale ?: Locale.getDefault(),
                bestArabicVoice,
                0.82f,
                1.00f,
            )
            SpeechLang.ENGLISH -> Quad(
                englishLocale ?: indonesianLocale ?: Locale.getDefault(),
                bestEnglishVoice,
                0.86f,
                1.01f,
            )
            SpeechLang.INDONESIAN -> Quad(
                indonesianLocale ?: Locale.getDefault(),
                bestIndonesianVoice,
                0.88f,
                1.02f,
            )
        }

        return try {
            engine.language = locale
            if (voice != null) {
                engine.voice = voice
            }
            engine.setSpeechRate(rate)
            engine.setPitch(pitch)

            val volumeBundle = Bundle().apply {
                putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, _uiState.value.effectiveVolume)
            }
            val batchId = UUID.randomUUID().toString().take(8)
            currentActiveBatchId = batchId

            chunks.forEachIndexed { index, chunk ->
                val isFirst = index == 0
                val isLast = index == chunks.lastIndex
                val queueMode = if (isFirst) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
                val uttId = if (isLast && chunk.pauseAfterMs == 0L) "${batchId}_${index}_last" else "${batchId}_$index"
                engine.speak(chunk.text, queueMode, volumeBundle, uttId)

                if (chunk.pauseAfterMs > 0L) {
                    val silenceId = if (isLast) "${batchId}_pause_${index}_last" else "${batchId}_pause_$index"
                    engine.playSilentUtterance(chunk.pauseAfterMs, TextToSpeech.QUEUE_ADD, silenceId)
                }
            }

            val ttsMode = if (voice != null && voice.quality >= Voice.QUALITY_HIGH) {
                AudioSourceMode.NEURAL_FEMALE_TTS
            } else {
                AudioSourceMode.DEVICE_TTS
            }
            markPlayingMetadata(request, ttsMode, recorded = false, fallback = true)
            true
        } catch (_: Exception) {
            updateIdleMetadata(request, recorded = false, fallback = true)
            false
        }
    }

    private fun attachMediaPlayerListeners(player: MediaPlayer) {
        player.setOnCompletionListener {
            abandonAudioFocus()
            mediaPlayerPaused = false
            _isSpeaking.value = false
            _isSalmaGreetingPlaying.value = false
            releaseMediaPlayerOnly()
            _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
        }
        player.setOnErrorListener { _, _, _ ->
            abandonAudioFocus()
            mediaPlayerPaused = false
            _isSpeaking.value = false
            _isSalmaGreetingPlaying.value = false
            releaseMediaPlayerOnly()
            _uiState.update { it.copy(playbackState = PlaybackState.IDLE) }
            true
        }
    }

    private fun markPlayingMetadata(
        request: AudioRequest,
        sourceMode: AudioSourceMode,
        recorded: Boolean,
        fallback: Boolean,
    ) {
        val isSalma = request.key == AudioCatalog.SALMA_GREETING_KEY
        _isSpeaking.value = true
        _isSalmaGreetingPlaying.value = isSalma
        _uiState.update {
            it.copy(
                playbackState = PlaybackState.PLAYING,
                activeKey = request.key,
                activeLabel = request.label,
                activeModuleId = request.moduleId,
                activeCategory = request.category,
                activeLang = request.lang,
                activeSourceMode = sourceMode,
                hasLastRequest = true,
                isCurrentRecorded = recorded,
                isUsingFallbackForMissingRecording = fallback,
            )
        }
    }

    private fun updateIdleMetadata(request: AudioRequest, recorded: Boolean, fallback: Boolean) {
        _isSpeaking.value = false
        _isSalmaGreetingPlaying.value = false
        _uiState.update {
            it.copy(
                playbackState = PlaybackState.IDLE,
                activeKey = request.key,
                activeLabel = request.label,
                activeModuleId = request.moduleId,
                activeCategory = request.category,
                activeLang = request.lang,
                hasLastRequest = true,
                isCurrentRecorded = recorded,
                isUsingFallbackForMissingRecording = fallback,
            )
        }
    }

    private fun applyCurrentVolumeToPlayer(duckFactor: Float = 1.0f) {
        val vol = (_uiState.value.effectiveVolume * duckFactor).coerceIn(0f, 1f)
        try {
            mediaPlayer?.setVolume(vol, vol)
        } catch (_: Exception) {
            // Safe ignore
        }
    }

    private fun stopAllPlaybackInternal(clearGreetingFlag: Boolean) {
        currentActiveBatchId = ""
        stopMediaPlayerOnly()
        try {
            tts?.stop()
        } catch (_: Exception) {
            // Safe stop
        }
        _isSpeaking.value = false
        if (clearGreetingFlag) {
            _isSalmaGreetingPlaying.value = false
        }
    }

    private fun stopMediaPlayerOnly() {
        mediaPlayerPaused = false
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
            // Ignore illegal state
        }
        releaseMediaPlayerOnly()
    }

    private fun releaseMediaPlayerOnly() {
        val mp = mediaPlayer
        mediaPlayer = null
        safeRelease(mp)
    }

    private fun safeRelease(player: MediaPlayer?) {
        try {
            player?.release()
        } catch (_: Exception) {
            // Safe release
        }
    }

    private fun buildSpeechAudioAttributes(): AudioAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
        .build()

    private fun requestAudioFocus() {
        val am = systemAudioManager ?: return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val req = focusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                    .setAudioAttributes(buildSpeechAudioAttributes())
                    .setOnAudioFocusChangeListener(audioFocusListener)
                    .build()
                    .also { focusRequest = it }
                am.requestAudioFocus(req)
            } else {
                @Suppress("DEPRECATION")
                am.requestAudioFocus(
                    audioFocusListener,
                    AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK,
                )
            }
        } catch (_: Exception) {
            // Safe ignore on restricted devices
        }
    }

    private fun abandonAudioFocus() {
        val am = systemAudioManager ?: return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                focusRequest?.let { am.abandonAudioFocusRequest(it) }
            } else {
                @Suppress("DEPRECATION")
                am.abandonAudioFocus(audioFocusListener)
            }
        } catch (_: Exception) {
            // Safe ignore
        }
    }

    private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

    companion object {
        private const val PREFS_NAME = "ceria_audio_prefs"
        private const val KEY_VOLUME = "audio_volume"
        private const val KEY_MUTED = "audio_muted"
    }
}
