package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahLetter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class AudioStatus {
    INITIALIZING,
    READY_ARABIC,
    READY_INDONESIAN,
    UNAVAILABLE,
}

enum class SpeechLang {
    ARABIC,
    INDONESIAN,
    ENGLISH,
}

class HijaiyahAudioPlayer(context: Context) {
    private val _status = MutableStateFlow(AudioStatus.INITIALIZING)
    val status: StateFlow<AudioStatus> = _status.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private var tts: TextToSpeech? = null
    private var arabicLocale: Locale? = null
    private var indonesianLocale: Locale? = null
    private var englishLocale: Locale? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { initStatus ->
                if (initStatus == TextToSpeech.SUCCESS) {
                    configureLanguages()
                } else {
                    _status.value = AudioStatus.UNAVAILABLE
                }
            }
            tts?.setOnUtteranceProgressListener(
                object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in API 21")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                    }
                },
            )
        } catch (_: Exception) {
            _status.value = AudioStatus.UNAVAILABLE
        }
    }

    private fun configureLanguages() {
        val engine = tts ?: return
        engine.setSpeechRate(0.78f)
        engine.setPitch(1.06f)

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

        _status.value = when {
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
                if (isLanguageSupported(engine, defaultLang)) {
                    AudioStatus.READY_INDONESIAN
                } else {
                    AudioStatus.UNAVAILABLE
                }
            }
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

    fun speakLetter(letter: HijaiyahLetter, harakat: HarakatType) {
        val engine = tts ?: return
        val statusNow = _status.value
        if (statusNow == AudioStatus.UNAVAILABLE || statusNow == AudioStatus.INITIALIZING) return

        val (text, locale) = if (arabicLocale != null) {
            letter.speechArabic(harakat) to arabicLocale!!
        } else {
            letter.speechIndonesian(harakat) to (indonesianLocale ?: Locale.getDefault())
        }
        speakInternal(engine, text, locale)
    }

    fun speakText(text: String, preferArabic: Boolean = false) {
        speak(text, if (preferArabic) SpeechLang.ARABIC else SpeechLang.INDONESIAN)
    }

    fun speak(text: String, lang: SpeechLang) {
        val engine = tts ?: return
        val statusNow = _status.value
        if (statusNow == AudioStatus.UNAVAILABLE || statusNow == AudioStatus.INITIALIZING) return

        val locale = when (lang) {
            SpeechLang.ARABIC -> arabicLocale ?: indonesianLocale ?: Locale.getDefault()
            SpeechLang.ENGLISH -> englishLocale ?: indonesianLocale ?: Locale.getDefault()
            SpeechLang.INDONESIAN -> indonesianLocale ?: Locale.getDefault()
        }
        speakInternal(engine, text, locale)
    }

    private fun speakInternal(engine: TextToSpeech, text: String, locale: Locale) {
        try {
            engine.language = locale
            engine.setSpeechRate(0.82f)
            engine.setPitch(1.06f)
            val utteranceId = UUID.randomUUID().toString()
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } catch (_: Exception) {
            _isSpeaking.value = false
        }
    }

    fun release() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
            // Safe cleanup
        } finally {
            tts = null
            _isSpeaking.value = false
        }
    }
}
