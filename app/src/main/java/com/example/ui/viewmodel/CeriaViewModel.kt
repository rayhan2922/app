package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioCategory
import com.example.audio.AudioPlaybackUiState
import com.example.audio.AudioStatus
import com.example.audio.CeriaAudioManager
import com.example.audio.SpeechLang
import com.example.data.local.CeriaIslamiDatabase
import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.HijaiyahProgressEntity
import com.example.data.local.ItemMasteryEntity
import com.example.data.local.LearningRepository
import com.example.data.local.StudySessionLogEntity
import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahData
import com.example.data.model.HijaiyahLetter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class HijaiyahTab {
    LEARN,
    QUIZ,
}

enum class QuizFeedback {
    NONE,
    CORRECT,
    WRONG,
}

data class QuizState(
    val targetLetter: HijaiyahLetter = HijaiyahData.letters.first(),
    val options: List<HijaiyahLetter> = HijaiyahData.letters.take(4),
    val selectedOptionId: String? = null,
    val feedback: QuizFeedback = QuizFeedback.NONE,
    val showNameHint: Boolean = false,
    val roundNumber: Int = 1,
    val sessionScore: Int = 0,
)

class CeriaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LearningRepository(
        CeriaIslamiDatabase.getInstance(application).learningDao(),
    )
    private val audioManager = CeriaAudioManager(application)

    val audioUiState: StateFlow<AudioPlaybackUiState> = audioManager.uiState
    val audioStatus: StateFlow<AudioStatus> = audioManager.status
    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val isSalmaGreetingPlaying: StateFlow<Boolean> = audioManager.isSalmaGreetingPlaying

    val childProfile: StateFlow<ChildProfileEntity> = repository.childProfile
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ChildProfileEntity(),
        )

    val progressMap: StateFlow<Map<String, HijaiyahProgressEntity>> = repository.progressList
        .map { list -> list.associateBy { it.letterId } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap(),
        )

    val itemMasteryList: StateFlow<List<ItemMasteryEntity>> = repository.itemMasteryList
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    val itemMasteryMap: StateFlow<Map<String, ItemMasteryEntity>> = repository.itemMasteryList
        .map { list -> list.associateBy { it.compositeKey } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap(),
        )

    val gameScoresMap: StateFlow<Map<String, GameScoreEntity>> = repository.gameScores
        .map { list -> list.associateBy { it.gameId } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap(),
        )

    val recentLogs: StateFlow<List<StudySessionLogEntity>> = repository.recentLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    private val _selectedTab = MutableStateFlow(HijaiyahTab.LEARN)
    val selectedTab: StateFlow<HijaiyahTab> = _selectedTab.asStateFlow()

    private val _selectedLetterIndex = MutableStateFlow(0)
    val selectedLetterIndex: StateFlow<Int> = _selectedLetterIndex.asStateFlow()

    private val _selectedHarakat = MutableStateFlow(HarakatType.BASE)
    val selectedHarakat: StateFlow<HarakatType> = _selectedHarakat.asStateFlow()

    private val _quizState = MutableStateFlow(createNextQuizState(round = 1, sessionScore = 0, previousId = null))
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    fun selectTab(tab: HijaiyahTab) {
        _selectedTab.value = tab
        if (tab == HijaiyahTab.QUIZ) {
            speakQuizPrompt()
        }
    }

    fun selectLetter(index: Int, speak: Boolean = true) {
        val safeIndex = index.coerceIn(0, HijaiyahData.letters.lastIndex)
        _selectedLetterIndex.value = safeIndex
        if (speak) {
            val letter = HijaiyahData.letters[safeIndex]
            playLetterAudio(letter, _selectedHarakat.value)
        }
    }

    fun selectNextLetter() {
        val next = (_selectedLetterIndex.value + 1) % HijaiyahData.letters.size
        selectLetter(next, speak = true)
    }

    fun selectPreviousLetter() {
        val size = HijaiyahData.letters.size
        val prev = (_selectedLetterIndex.value - 1 + size) % size
        selectLetter(prev, speak = true)
    }

    fun selectHarakat(harakat: HarakatType, speak: Boolean = true) {
        _selectedHarakat.value = harakat
        if (speak) {
            val letter = HijaiyahData.letters[_selectedLetterIndex.value]
            playLetterAudio(letter, harakat)
        }
    }

    fun playCurrentLetterAudio() {
        val letter = HijaiyahData.letters[_selectedLetterIndex.value]
        playLetterAudio(letter, _selectedHarakat.value)
    }

    fun playLetterAudio(letter: HijaiyahLetter, harakat: HarakatType) {
        audioManager.playHijaiyahLetter(letter, harakat)
        viewModelScope.launch {
            repository.recordListen(letter.id)
        }
    }

    fun speakPreviewText(text: String, preferArabic: Boolean = false, label: String = "Contoh Pelafalan") {
        audioManager.speak(
            text = text,
            lang = if (preferArabic) SpeechLang.ARABIC else SpeechLang.INDONESIAN,
            label = label,
            moduleId = "hijaiyah",
        )
    }

    fun speakWithLang(text: String, lang: SpeechLang, label: String = "Panduan Audio", moduleId: String = "general") {
        audioManager.speak(text, lang, label = label, moduleId = moduleId)
    }

    fun playModuleGuide(moduleId: String, label: String, guideAssetKey: String, text: String) {
        audioManager.playModuleGuide(moduleId, label, guideAssetKey, text)
    }

    fun playSalmaGreeting() {
        audioManager.playSalmaGreeting()
    }

    fun toggleSalmaGreeting() {
        audioManager.toggleSalmaGreeting()
    }

    fun stopSalmaGreeting() {
        audioManager.stop()
    }

    fun toggleAudioPlayPause() = audioManager.togglePlayPause()

    fun pauseAudio() = audioManager.pause()

    fun resumeAudio() = audioManager.resume()

    fun replayAudio() = audioManager.replay()

    fun stopAudio() = audioManager.stop()

    fun setAudioVolume(volume: Float) = audioManager.setVolume(volume)

    fun toggleAudioMute() = audioManager.toggleMute()

    fun playGameAudio(text: String, lang: SpeechLang = SpeechLang.INDONESIAN) {
        val isPraise = text.startsWith("MasyaAllah", ignoreCase = true) ||
            text.startsWith("Benar", ignoreCase = true) ||
            text.startsWith("Cocok", ignoreCase = true)
        val isRetry = text.contains("coba lagi", ignoreCase = true) || text.contains("belum tepat", ignoreCase = true)
        if (isPraise || isRetry) {
            audioManager.playFeedback(text, moduleId = "game", isPraise = isPraise)
        } else {
            audioManager.speak(text, lang, label = "Instruksi Permainan", moduleId = "game")
        }
    }

    fun playReportSummary(text: String) {
        audioManager.playModuleGuide(
            moduleId = "rapor",
            label = "Ringkasan Rapor",
            guideAssetKey = com.example.audio.AudioCatalog.GUIDE_REPORT,
            text = text,
        )
    }

    fun playHijaiyahGuideIfAvailable() {
        audioManager.playRecordedIfAvailable(
            assetKey = com.example.audio.AudioCatalog.GUIDE_HIJAIYAH,
            label = "Panduan Huruf Hijaiyah",
            moduleId = "hijaiyah",
        )
    }

    fun playGameIntroIfAvailable(gameId: String, gameTitle: String) {
        audioManager.playGameIntroIfAvailable(gameId, gameTitle)
    }

    fun toggleMastered(letterId: String) {
        viewModelScope.launch {
            repository.toggleMastered(letterId)
        }
    }

    fun toggleItemMastered(moduleId: String, itemId: String, label: String) {
        viewModelScope.launch {
            repository.toggleItemMastered(moduleId, itemId, label)
        }
    }

    fun recordItemListen(
        moduleId: String,
        itemId: String,
        text: String,
        lang: SpeechLang = SpeechLang.INDONESIAN,
        label: String? = null,
    ) {
        val displayLabel = label ?: when {
            itemId.endsWith("_guide") -> "Panduan Bu Guru Salma"
            text.length <= 36 -> text
            else -> text.take(33) + "…"
        }
        val category = when {
            itemId.endsWith("_guide") -> AudioCategory.INSTRUCTION
            lang == SpeechLang.ARABIC -> AudioCategory.PRAYER_ARABIC
            lang == SpeechLang.ENGLISH -> AudioCategory.ENGLISH
            else -> AudioCategory.LEARNING_ITEM
        }
        audioManager.playItem(
            moduleId = moduleId,
            itemId = itemId,
            label = displayLabel,
            text = text,
            lang = lang,
            category = category,
        )
        viewModelScope.launch {
            repository.recordItemListen(moduleId, itemId)
        }
    }

    fun recordGameResult(gameId: String, gameTitle: String, score: Int, starsEarned: Int) {
        viewModelScope.launch {
            repository.recordGameResult(gameId, gameTitle, score, starsEarned)
        }
    }

    fun addBonusStar(moduleId: String, activityTitle: String, stars: Int = 1) {
        viewModelScope.launch {
            repository.addBonusStar(moduleId, activityTitle, stars)
        }
    }

    fun selectAvatar(avatar: String) {
        viewModelScope.launch {
            repository.updateAvatar(avatar)
        }
        val (itemId, greeting, label) = if (avatar == "girl") {
            Triple("greeting_aisyah", "Assalamu'alaikum! Aku Aisyah. Ayo belajar bersama!", "Sapaan Aisyah")
        } else {
            Triple("greeting_rayyan", "Assalamu'alaikum! Aku Rayyan. Ayo belajar bersama!", "Sapaan Rayyan")
        }
        audioManager.playItem(
            moduleId = "alphabet",
            itemId = itemId,
            label = label,
            text = greeting,
            lang = SpeechLang.INDONESIAN,
            category = AudioCategory.GREETING,
        )
    }

    fun updateChildName(name: String) {
        viewModelScope.launch {
            repository.updateChildName(name)
        }
    }

    fun updateChildAge(age: Int) {
        viewModelScope.launch {
            repository.updateChildAge(age)
        }
    }

    fun updateDailyGoalMinutes(minutes: Int) {
        viewModelScope.launch {
            repository.updateDailyGoalMinutes(minutes)
        }
    }

    fun verifyParentPin(pin: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val ok = repository.verifyParentPin(pin)
            onResult(ok)
        }
    }

    fun updateParentPin(newPin: String) {
        viewModelScope.launch {
            repository.updateParentPin(newPin)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
        _quizState.value = createNextQuizState(round = 1, sessionScore = 0, previousId = null)
    }

    fun speakQuizPrompt() {
        val target = _quizState.value.targetLetter
        audioManager.playHijaiyahLetter(target, HarakatType.BASE)
    }

    fun toggleQuizHint() {
        _quizState.value = _quizState.value.copy(showNameHint = !_quizState.value.showNameHint)
    }

    fun submitQuizAnswer(option: HijaiyahLetter) {
        val current = _quizState.value
        if (current.feedback == QuizFeedback.CORRECT) return

        val isCorrect = option.id == current.targetLetter.id
        if (isCorrect) {
            _quizState.value = current.copy(
                selectedOptionId = option.id,
                feedback = QuizFeedback.CORRECT,
                sessionScore = current.sessionScore + 1,
            )
            audioManager.playFeedback("MasyaAllah, benar! Ini huruf ${option.name}", moduleId = "hijaiyah", isPraise = true)
            viewModelScope.launch {
                repository.recordQuizCorrect(option.id)
            }
        } else {
            _quizState.value = current.copy(
                selectedOptionId = option.id,
                feedback = QuizFeedback.WRONG,
            )
            audioManager.playFeedback("Coba lagi ya, semangat!", moduleId = "hijaiyah", isPraise = false)
            viewModelScope.launch {
                repository.recordQuizAttempt()
            }
        }
    }

    fun nextQuizQuestion() {
        val current = _quizState.value
        val next = createNextQuizState(
            round = current.roundNumber + 1,
            sessionScore = current.sessionScore,
            previousId = current.targetLetter.id,
        )
        _quizState.value = next
        audioManager.playHijaiyahLetter(next.targetLetter, HarakatType.BASE)
    }

    private fun createNextQuizState(round: Int, sessionScore: Int, previousId: String?): QuizState {
        val pool = HijaiyahData.letters.filterNot { it.id == previousId }
        val target = pool.random()
        val distractors = HijaiyahData.letters.filterNot { it.id == target.id }.shuffled().take(3)
        val options = (distractors + target).shuffled()
        return QuizState(
            targetLetter = target,
            options = options,
            selectedOptionId = null,
            feedback = QuizFeedback.NONE,
            showNameHint = false,
            roundNumber = round,
            sessionScore = sessionScore,
        )
    }

    override fun onCleared() {
        audioManager.release()
        super.onCleared()
    }
}
