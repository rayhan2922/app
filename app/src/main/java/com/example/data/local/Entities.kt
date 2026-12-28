package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hijaiyah_progress")
data class HijaiyahProgressEntity(
    @PrimaryKey val letterId: String,
    val listenCount: Int = 0,
    val isMastered: Boolean = false,
    val quizCorrectCount: Int = 0,
    val lastPracticedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "child_profile")
data class ChildProfileEntity(
    @PrimaryKey val id: Int = 1,
    val childName: String = "Sahabat Ceria",
    val selectedAvatar: String = "boy",
    val totalQuizStars: Int = 0,
    val totalQuizzesPlayed: Int = 0,
    val childAge: Int = 5,
    val parentPinHash: String = DEFAULT_PIN_HASH,
    val dailyGoalMinutes: Int = 15,
    val streakDays: Int = 1,
    val lastActiveDay: String = "",
) {
    companion object {
        // SHA-256 of "ceria_islami_salt:1234"
        const val DEFAULT_PIN_HASH = "85f6e8a4bc4c4e575437c072abd202db172f824448866c6a28a4636bc73c2d0f"
    }
}

@Entity(tableName = "item_mastery")
data class ItemMasteryEntity(
    @PrimaryKey val compositeKey: String,
    val moduleId: String,
    val itemId: String,
    val isMastered: Boolean = false,
    val listenCount: Int = 0,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "game_score")
data class GameScoreEntity(
    @PrimaryKey val gameId: String,
    val bestScore: Int = 0,
    val timesPlayed: Int = 0,
    val starsEarned: Int = 0,
    val lastPlayedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "study_session_log")
data class StudySessionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val moduleId: String,
    val activityTitle: String,
    val starsDelta: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
)
