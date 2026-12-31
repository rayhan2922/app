package com.example.audio

import android.content.Context
import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahLetter
import kotlinx.coroutines.flow.StateFlow

/**
 * Compatibility facade over [CeriaAudioManager] so all audio calls across CERIA ISLAMI
 * share one centralized engine and never play two audios simultaneously.
 */
class HijaiyahAudioPlayer(
    context: Context,
    private val manager: CeriaAudioManager = CeriaAudioManager(context),
) {
    val uiState: StateFlow<AudioPlaybackUiState> = manager.uiState
    val status: StateFlow<AudioStatus> = manager.status
    val isSpeaking: StateFlow<Boolean> = manager.isSpeaking
    val isSalmaGreetingPlaying: StateFlow<Boolean> = manager.isSalmaGreetingPlaying

    fun speakLetter(letter: HijaiyahLetter, harakat: HarakatType) = manager.playHijaiyahLetter(letter, harakat)

    fun playAssetOrSpeak(
        assetPathWithoutExt: String?,
        fallbackText: String,
        lang: SpeechLang = SpeechLang.INDONESIAN,
    ) = manager.play(
        AudioRequest(
            key = assetPathWithoutExt ?: fallbackText.hashCode().toString(),
            label = fallbackText.take(40),
            moduleId = "general",
            text = fallbackText,
            lang = lang,
            assetPathWithoutExt = assetPathWithoutExt,
        ),
    )

    fun speakText(text: String, preferArabic: Boolean = false) =
        manager.speak(text, if (preferArabic) SpeechLang.ARABIC else SpeechLang.INDONESIAN)

    fun speak(text: String, lang: SpeechLang) = manager.speak(text, lang)

    fun playSalmaGreeting(): Boolean = manager.playSalmaGreeting()

    fun stopSalmaGreeting() = manager.stop()

    fun release() = manager.release()
}
