package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioStatus
import com.example.audio.HijaiyahAudioPlayer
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
    private val audioPlayer = HijaiyahAudioPlayer(application)

    val audioStatus: StateFlow<AudioStatus> = audioPlayer.status
    val isSpeaking: StateFlow<Boolean> = audioPlayer.isSpeaking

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
        audioPlayer.speakLetter(letter, harakat)
        viewModelScope.launch {
            repository.recordListen(letter.id)
        }
    }

    fun speakPreviewText(text: String, preferArabic: Boolean = false) {
        audioPlayer.speakText(text, preferArabic = preferArabic)
    }

    fun speakWithLang(text: String, lang: SpeechLang) {
        audioPlayer.speak(text, lang)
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

    fun recordItemListen(moduleId: String, itemId: String, text: String, lang: SpeechLang = SpeechLang.INDONESIAN) {
        audioPlayer.speak(text, lang)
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
        val greeting = if (avatar == "girl") {
            "Assalamu'alaikum, aku Aisyah. Ayo belajar bersama!"
        } else {
            "Assalamu'alaikum, aku Rayyan. Ayo belajar bersama!"
        }
        audioPlayer.speakText(greeting, preferArabic = false)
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
        audioPlayer.speakLetter(target, HarakatType.BASE)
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
            audioPlayer.speakText("MasyaAllah, benar! Ini huruf ${option.name}", preferArabic = false)
            viewModelScope.launch {
                repository.recordQuizCorrect(option.id)
            }
        } else {
            _quizState.value = current.copy(
                selectedOptionId = option.id,
                feedback = QuizFeedback.WRONG,
            )
            audioPlayer.speakText("Coba lagi ya, semangat!", preferArabic = false)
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
        audioPlayer.speakLetter(next.targetLetter, HarakatType.BASE)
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
        audioPlayer.release()
        super.onCleared()
    }
}
