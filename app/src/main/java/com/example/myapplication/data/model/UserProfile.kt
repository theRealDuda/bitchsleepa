package com.example.myapplication.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * User profile and preferences
 */
@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey
    val id: Long = 1, // Single user profile
    val name: String? = null,
    val birthYear: Int? = null,
    val trackingCycle: Boolean = true,
    val averageCycleLength: Int = 28, // days
    val averagePeriodLength: Int = 5, // days
    val lastPeriodStartDate: LocalDate? = null,
    val lifeStage: LifeStage = LifeStage.REPRODUCTIVE,
    val goalSleepHours: Float = 8.0f,
    val preferredBedtime: String? = null, // e.g., "22:30"
    val preferredWakeTime: String? = null, // e.g., "06:30"
    val onboardingCompleted: Boolean = false
)

enum class LifeStage(val displayName: String) {
    REPRODUCTIVE("Reproductive Years"),
    PREGNANT("Pregnant"),
    POSTPARTUM("Postpartum"),
    PERIMENOPAUSE("Perimenopause"),
    MENOPAUSE("Menopause"),
    POSTMENOPAUSE("Postmenopause"),
    NOT_TRACKING("Not Tracking Cycle")
}
