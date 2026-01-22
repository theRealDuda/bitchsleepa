package com.example.myapplication.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.data.model.*

/**
 * Main database for the Sleep Tracker app
 * Stores all sleep sessions, cycle data, symptoms, and user profile locally
 */
@Database(
    entities = [
        SleepSession::class,
        CycleData::class,
        Symptom::class,
        UserProfile::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SleepTrackerDatabase : RoomDatabase() {

    abstract fun sleepSessionDao(): SleepSessionDao
    abstract fun cycleDataDao(): CycleDataDao
    abstract fun symptomDao(): SymptomDao
    abstract fun userProfileDao(): UserProfileDao

    companion object {
        @Volatile
        private var INSTANCE: SleepTrackerDatabase? = null

        fun getDatabase(context: Context): SleepTrackerDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SleepTrackerDatabase::class.java,
                    "sleep_tracker_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
