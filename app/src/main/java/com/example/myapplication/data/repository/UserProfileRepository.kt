package com.example.myapplication.data.repository

import com.example.myapplication.data.local.UserProfileDao
import com.example.myapplication.data.model.UserProfile
import kotlinx.coroutines.flow.Flow

/**
 * Repository for User Profile data
 */
class UserProfileRepository(private val userProfileDao: UserProfileDao) {

    val userProfile: Flow<UserProfile?> = userProfileDao.getUserProfile()

    suspend fun getUserProfileOnce(): UserProfile? {
        return userProfileDao.getUserProfileOnce()
    }

    suspend fun createOrUpdateProfile(profile: UserProfile) {
        userProfileDao.insertProfile(profile)
    }

    suspend fun updateProfile(profile: UserProfile) {
        userProfileDao.updateProfile(profile)
    }

    suspend fun completeOnboarding(profile: UserProfile) {
        val updatedProfile = profile.copy(onboardingCompleted = true)
        userProfileDao.updateProfile(updatedProfile)
    }

    suspend fun isOnboardingCompleted(): Boolean {
        return userProfileDao.getUserProfileOnce()?.onboardingCompleted ?: false
    }
}
