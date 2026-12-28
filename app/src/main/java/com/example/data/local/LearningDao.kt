package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {
    @Query("SELECT * FROM hijaiyah_progress")
    fun observeAllProgress(): Flow<List<HijaiyahProgressEntity>>

    @Query("SELECT * FROM hijaiyah_progress WHERE letterId = :letterId LIMIT 1")
    suspend fun getProgress(letterId: String): HijaiyahProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(entity: HijaiyahProgressEntity)

    @Query("DELETE FROM hijaiyah_progress")
    suspend fun clearAllProgress()

    @Query("SELECT * FROM child_profile WHERE id = 1 LIMIT 1")
    fun observeProfile(): Flow<ChildProfileEntity?>

    @Query("SELECT * FROM child_profile WHERE id = 1 LIMIT 1")
    suspend fun getProfile(): ChildProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ChildProfileEntity)

    // Multi-module item mastery
    @Query("SELECT * FROM item_mastery")
    fun observeAllItemMastery(): Flow<List<ItemMasteryEntity>>

    @Query("SELECT * FROM item_mastery WHERE compositeKey = :key LIMIT 1")
    suspend fun getItemMastery(key: String): ItemMasteryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertItemMastery(entity: ItemMasteryEntity)

    @Query("DELETE FROM item_mastery")
    suspend fun clearAllItemMastery()

    // Educational game scores
    @Query("SELECT * FROM game_score")
    fun observeAllGameScores(): Flow<List<GameScoreEntity>>

    @Query("SELECT * FROM game_score WHERE gameId = :gameId LIMIT 1")
    suspend fun getGameScore(gameId: String): GameScoreEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGameScore(entity: GameScoreEntity)

    @Query("DELETE FROM game_score")
    suspend fun clearAllGameScores()

    // Study activity history logs
    @Query("SELECT * FROM study_session_log ORDER BY timestamp DESC LIMIT 40")
    fun observeRecentLogs(): Flow<List<StudySessionLogEntity>>

    @Insert
    suspend fun insertLog(log: StudySessionLogEntity)

    @Query("DELETE FROM study_session_log")
    suspend fun clearAllLogs()
}
