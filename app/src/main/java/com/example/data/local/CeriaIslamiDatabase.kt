package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        HijaiyahProgressEntity::class,
        ChildProfileEntity::class,
        ItemMasteryEntity::class,
        GameScoreEntity::class,
        StudySessionLogEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class CeriaIslamiDatabase : RoomDatabase() {
    abstract fun learningDao(): LearningDao

    companion object {
        @Volatile
        private var instance: CeriaIslamiDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE child_profile ADD COLUMN childAge INTEGER NOT NULL DEFAULT 5")
                db.execSQL(
                    "ALTER TABLE child_profile ADD COLUMN parentPinHash TEXT NOT NULL DEFAULT '${ChildProfileEntity.DEFAULT_PIN_HASH}'",
                )
                db.execSQL("ALTER TABLE child_profile ADD COLUMN dailyGoalMinutes INTEGER NOT NULL DEFAULT 15")
                db.execSQL("ALTER TABLE child_profile ADD COLUMN streakDays INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE child_profile ADD COLUMN lastActiveDay TEXT NOT NULL DEFAULT ''")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS item_mastery (
                        compositeKey TEXT NOT NULL PRIMARY KEY,
                        moduleId TEXT NOT NULL,
                        itemId TEXT NOT NULL,
                        isMastered INTEGER NOT NULL,
                        listenCount INTEGER NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS game_score (
                        gameId TEXT NOT NULL PRIMARY KEY,
                        bestScore INTEGER NOT NULL,
                        timesPlayed INTEGER NOT NULL,
                        starsEarned INTEGER NOT NULL,
                        lastPlayedAt INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS study_session_log (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        moduleId TEXT NOT NULL,
                        activityTitle TEXT NOT NULL,
                        starsDelta INTEGER NOT NULL,
                        timestamp INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
            }
        }

        fun getInstance(context: Context): CeriaIslamiDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CeriaIslamiDatabase::class.java,
                    "ceria_islami_local.db",
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
