package com.example.data.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LearningRepository(private val dao: LearningDao) {
    val progressList: Flow<List<HijaiyahProgressEntity>> = dao.observeAllProgress()

    val itemMasteryList: Flow<List<ItemMasteryEntity>> = dao.observeAllItemMastery()

    val gameScores: Flow<List<GameScoreEntity>> = dao.observeAllGameScores()

    val recentLogs: Flow<List<StudySessionLogEntity>> = dao.observeRecentLogs()

    val childProfile: Flow<ChildProfileEntity> = dao.observeProfile().map { entity ->
        entity ?: ChildProfileEntity()
    }

    suspend fun recordListen(letterId: String) {
        touchStreakIfNeeded()
        val current = dao.getProgress(letterId)
        val updated = (current ?: HijaiyahProgressEntity(letterId = letterId)).copy(
            listenCount = (current?.listenCount ?: 0) + 1,
            lastPracticedAt = System.currentTimeMillis(),
        )
        dao.upsertProgress(updated)
    }

    suspend fun toggleMastered(letterId: String) {
        touchStreakIfNeeded()
        val current = dao.getProgress(letterId)
        val nowMastered = !(current?.isMastered ?: false)
        val updated = (current ?: HijaiyahProgressEntity(letterId = letterId)).copy(
            isMastered = nowMastered,
            lastPracticedAt = System.currentTimeMillis(),
        )
        dao.upsertProgress(updated)
        if (nowMastered) {
            dao.insertLog(
                StudySessionLogEntity(
                    moduleId = "hijaiyah",
                    activityTitle = "Lancar huruf Hijaiyah: $letterId",
                    starsDelta = 0,
                ),
            )
        }
    }

    suspend fun recordQuizCorrect(letterId: String) {
        touchStreakIfNeeded()
        val currentProgress = dao.getProgress(letterId)
        val updatedProgress = (currentProgress ?: HijaiyahProgressEntity(letterId = letterId)).copy(
            quizCorrectCount = (currentProgress?.quizCorrectCount ?: 0) + 1,
            lastPracticedAt = System.currentTimeMillis(),
        )
        dao.upsertProgress(updatedProgress)

        addStarsInternal(delta = 1, quizzesIncrement = 1)
        dao.insertLog(
            StudySessionLogEntity(
                moduleId = "hijaiyah",
                activityTitle = "Kuis Hijaiyah benar ($letterId)",
                starsDelta = 1,
            ),
        )
    }

    suspend fun recordQuizAttempt() {
        val currentProfile = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(
            currentProfile.copy(totalQuizzesPlayed = currentProfile.totalQuizzesPlayed + 1),
        )
    }

    suspend fun recordItemListen(moduleId: String, itemId: String) {
        touchStreakIfNeeded()
        val key = "$moduleId:$itemId"
        val current = dao.getItemMastery(key)
        val updated = (current ?: ItemMasteryEntity(compositeKey = key, moduleId = moduleId, itemId = itemId)).copy(
            listenCount = (current?.listenCount ?: 0) + 1,
            updatedAt = System.currentTimeMillis(),
        )
        dao.upsertItemMastery(updated)
    }

    suspend fun toggleItemMastered(moduleId: String, itemId: String, label: String) {
        touchStreakIfNeeded()
        val key = "$moduleId:$itemId"
        val current = dao.getItemMastery(key)
        val nowMastered = !(current?.isMastered ?: false)
        val updated = (current ?: ItemMasteryEntity(compositeKey = key, moduleId = moduleId, itemId = itemId)).copy(
            isMastered = nowMastered,
            updatedAt = System.currentTimeMillis(),
        )
        dao.upsertItemMastery(updated)
        if (nowMastered) {
            addStarsInternal(delta = 1, quizzesIncrement = 0)
            dao.insertLog(
                StudySessionLogEntity(
                    moduleId = moduleId,
                    activityTitle = "Menguasai: $label",
                    starsDelta = 1,
                ),
            )
        }
    }

    suspend fun recordGameResult(gameId: String, gameTitle: String, score: Int, starsEarned: Int) {
        touchStreakIfNeeded()
        val current = dao.getGameScore(gameId)
        val updated = GameScoreEntity(
            gameId = gameId,
            bestScore = maxOf(current?.bestScore ?: 0, score),
            timesPlayed = (current?.timesPlayed ?: 0) + 1,
            starsEarned = (current?.starsEarned ?: 0) + starsEarned,
            lastPlayedAt = System.currentTimeMillis(),
        )
        dao.upsertGameScore(updated)
        if (starsEarned > 0) {
            addStarsInternal(delta = starsEarned, quizzesIncrement = 1)
        } else {
            recordQuizAttempt()
        }
        dao.insertLog(
            StudySessionLogEntity(
                moduleId = "game_edukasi",
                activityTitle = "Main $gameTitle (Skor $score)",
                starsDelta = starsEarned,
            ),
        )
    }

    suspend fun addBonusStar(moduleId: String, activityTitle: String, stars: Int = 1) {
        touchStreakIfNeeded()
        addStarsInternal(delta = stars, quizzesIncrement = 0)
        dao.insertLog(
            StudySessionLogEntity(
                moduleId = moduleId,
                activityTitle = activityTitle,
                starsDelta = stars,
            ),
        )
    }

    suspend fun updateAvatar(avatar: String) {
        val current = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(selectedAvatar = avatar))
    }

    suspend fun updateChildName(name: String) {
        val cleaned = name.trim().take(24).ifEmpty { "Sahabat Ceria" }
        val current = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(childName = cleaned))
    }

    suspend fun updateChildAge(age: Int) {
        val safeAge = age.coerceIn(4, 6)
        val current = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(childAge = safeAge))
    }

    suspend fun updateDailyGoalMinutes(minutes: Int) {
        val safeMinutes = minutes.coerceIn(5, 60)
        val current = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(current.copy(dailyGoalMinutes = safeMinutes))
    }

    suspend fun verifyParentPin(pin: String): Boolean {
        val current = dao.getProfile() ?: ChildProfileEntity()
        return hashPin(pin) == current.parentPinHash
    }

    suspend fun updateParentPin(newPin: String) {
        if (newPin.length == 4 && newPin.all { it.isDigit() }) {
            val current = dao.getProfile() ?: ChildProfileEntity()
            dao.upsertProfile(current.copy(parentPinHash = hashPin(newPin)))
        }
    }

    suspend fun resetAllProgress() {
        dao.clearAllProgress()
        dao.clearAllItemMastery()
        dao.clearAllGameScores()
        dao.clearAllLogs()
        val current = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(
            current.copy(
                totalQuizStars = 0,
                totalQuizzesPlayed = 0,
                streakDays = 1,
            ),
        )
    }

    private suspend fun addStarsInternal(delta: Int, quizzesIncrement: Int) {
        val currentProfile = dao.getProfile() ?: ChildProfileEntity()
        dao.upsertProfile(
            currentProfile.copy(
                totalQuizStars = currentProfile.totalQuizStars + delta,
                totalQuizzesPlayed = currentProfile.totalQuizzesPlayed + quizzesIncrement,
            ),
        )
    }

    private suspend fun touchStreakIfNeeded() {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val current = dao.getProfile() ?: ChildProfileEntity()
        if (current.lastActiveDay == today) return

        val nextStreak = if (current.lastActiveDay.isEmpty()) 1 else {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val prevMillis = runCatching { sdf.parse(current.lastActiveDay)?.time }.getOrNull()
            val todayMillis = runCatching { sdf.parse(today)?.time }.getOrNull()
            if (prevMillis != null && todayMillis != null) {
                val diffDays = ((todayMillis - prevMillis) / 86_400_000L).toInt()
                if (diffDays == 1) current.streakDays + 1 else 1
            } else {
                1
            }
        }
        dao.upsertProfile(current.copy(streakDays = nextStreak, lastActiveDay = today))
    }

    companion object {
        fun hashPin(pin: String): String {
            val bytes = MessageDigest.getInstance("SHA-256")
                .digest("ceria_islami_salt:$pin".toByteArray(Charsets.UTF_8))
            return bytes.joinToString("") { "%02x".format(it) }
        }
    }
}
