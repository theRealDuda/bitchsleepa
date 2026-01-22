package com.example.myapplication.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.SleepTrackerDatabase
import com.example.myapplication.data.model.LifeStage
import com.example.myapplication.data.model.UserProfile
import com.example.myapplication.data.repository.CycleRepository
import com.example.myapplication.data.repository.UserProfileRepository
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * ViewModel for Onboarding screen
 */
class OnboardingViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SleepTrackerDatabase.getDatabase(application)
    private val userProfileRepository = UserProfileRepository(database.userProfileDao())
    private val cycleRepository = CycleRepository(database.cycleDataDao())

    fun completeOnboarding(
        name: String?,
        trackingCycle: Boolean,
        lifeStage: LifeStage,
        lastPeriodDate: LocalDate?,
        cycleLength: Int,
        periodLength: Int,
        goalSleepHours: Float
    ) {
        viewModelScope.launch {
            // Create user profile
            val profile = UserProfile(
                name = name,
                trackingCycle = trackingCycle,
                averageCycleLength = cycleLength,
                averagePeriodLength = periodLength,
                lastPeriodStartDate = lastPeriodDate,
                lifeStage = if (trackingCycle) lifeStage else LifeStage.NOT_TRACKING,
                goalSleepHours = goalSleepHours,
                onboardingCompleted = true
            )

            userProfileRepository.createOrUpdateProfile(profile)

            // If tracking cycle and have a last period date, populate cycle data
            if (trackingCycle && lastPeriodDate != null) {
                cycleRepository.populateCycleData(
                    lastPeriodDate = lastPeriodDate,
                    periodLength = periodLength,
                    cycleLength = cycleLength,
                    daysToPopulate = 90
                )
            }
        }
    }
}
