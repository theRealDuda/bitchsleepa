package com.example.myapplication.data.repository

import com.example.myapplication.data.local.SleepSessionDao
import com.example.myapplication.data.model.SleepSession
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

/**
 * Repository for Sleep Session data
 * Provides a clean API for the rest of the app to access sleep data
 */
class SleepRepository(private val sleepSessionDao: SleepSessionDao) {

    val allSessions: Flow<List<SleepSession>> = sleepSessionDao.getAllSessions()

    fun getRecentSessions(limit: Int = 7): Flow<List<SleepSession>> {
        return sleepSessionDao.getRecentSessions(limit)
    }

    fun getSessionsInRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<SleepSession>> {
        return sleepSessionDao.getSessionsInRange(startDate, endDate)
    }

    suspend fun getSessionById(id: Long): SleepSession? {
        return sleepSessionDao.getSessionById(id)
    }

    suspend fun getActiveSleepSession(): SleepSession? {
        return sleepSessionDao.getActiveSleepSession()
    }

    suspend fun startSleepSession(): Long {
        val session = SleepSession(
            startTime = LocalDateTime.now(),
            endTime = null
        )
        return sleepSessionDao.insertSession(session)
    }

    suspend fun endSleepSession(sessionId: Long, sleepQualityScore: Float? = null) {
        val session = sleepSessionDao.getSessionById(sessionId)
        session?.let {
            val updatedSession = it.copy(
                endTime = LocalDateTime.now(),
                sleepQualityScore = sleepQualityScore
            )
            sleepSessionDao.updateSession(updatedSession)
        }
    }

    suspend fun insertSession(session: SleepSession): Long {
        return sleepSessionDao.insertSession(session)
    }

    suspend fun updateSession(session: SleepSession) {
        sleepSessionDao.updateSession(session)
    }

    suspend fun deleteSession(session: SleepSession) {
        sleepSessionDao.deleteSession(session)
    }
}
