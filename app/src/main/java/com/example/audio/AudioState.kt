package com.example.audio

enum class PlaybackState {
    IDLE,
    PLAYING,
    PAUSED,
}

enum class AudioCategory {
    GREETING,
    INSTRUCTION,
    LEARNING_ITEM,
    PRAYER_ARABIC,
    ENGLISH,
    PRAISE,
    MOTIVATION,
    REPORT,
}

enum class AudioSourceMode {
    RECORDED_LOCAL,
    NEURAL_FEMALE_TTS,
    DEVICE_TTS,
    UNAVAILABLE,
}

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

data class SpeechChunk(
    val text: String,
    val pauseAfterMs: Long,
)

/**
 * Unified descriptor for every playable sound across all 12 learning modules in CERIA ISLAMI.
 */
data class AudioRequest(
    val key: String,
    val label: String,
    val moduleId: String,
    val text: String,
    val lang: SpeechLang = SpeechLang.INDONESIAN,
    val category: AudioCategory = AudioCategory.LEARNING_ITEM,
    val assetPathWithoutExt: String? = null,
    val rawResId: Int? = null,
    val allowTtsFallback: Boolean = true,
)

/**
 * Observable snapshot consumed by the global docked audio bar and live module indicators.
 */
data class AudioPlaybackUiState(
    val playbackState: PlaybackState = PlaybackState.IDLE,
    val status: AudioStatus = AudioStatus.INITIALIZING,
    val activeKey: String = "",
    val activeLabel: String = "",
    val activeModuleId: String = "",
    val activeCategory: AudioCategory = AudioCategory.GREETING,
    val activeLang: SpeechLang = SpeechLang.INDONESIAN,
    val activeSourceMode: AudioSourceMode = AudioSourceMode.UNAVAILABLE,
    val volume: Float = 1.0f,
    val isMuted: Boolean = false,
    val hasLastRequest: Boolean = false,
    val isCurrentRecorded: Boolean = false,
    val isUsingFallbackForMissingRecording: Boolean = false,
) {
    val isPlaying: Boolean
        get() = playbackState == PlaybackState.PLAYING

    val isPaused: Boolean
        get() = playbackState == PlaybackState.PAUSED

    val isSalmaGreetingPlaying: Boolean
        get() = isPlaying && activeKey == AudioCatalog.SALMA_GREETING_KEY

    val effectiveVolume: Float
        get() = if (isMuted) 0f else volume.coerceIn(0f, 1f)
}
