package com.example.myapplication.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

/**
 * Represents a sleep tracking session
 */
@Entity(tableName = "sleep_sessions")
data class SleepSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime?,
    val sleepQualityScore: Float? = null, // 0-100 scale
    val deepSleepMinutes: Int? = null,
    val lightSleepMinutes: Int? = null,
    val remSleepMinutes: Int? = null,
    val awakeDuringNight: Int? = null, // Number of awakenings
    val snoringDetected: Boolean = false,
    val notes: String? = null,
    val audioRecordingPath: String? = null
) {
    /**
     * Calculate total sleep duration in minutes
     */
    fun getTotalSleepMinutes(): Int? {
        return endTime?.let {
            java.time.Duration.between(startTime, it).toMinutes().toInt()
        }
    }
}
