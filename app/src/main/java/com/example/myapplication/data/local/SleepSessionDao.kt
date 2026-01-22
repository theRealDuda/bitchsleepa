package com.example.myapplication.data.local

import androidx.room.*
import com.example.myapplication.data.model.SleepSession
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

/**
 * Data Access Object for Sleep Sessions
 */
@Dao
interface SleepSessionDao {

    @Query("SELECT * FROM sleep_sessions ORDER BY startTime DESC")
    fun getAllSessions(): Flow<List<SleepSession>>

    @Query("SELECT * FROM sleep_sessions WHERE id = :id")
    suspend fun getSessionById(id: Long): SleepSession?

    @Query("SELECT * FROM sleep_sessions WHERE startTime >= :startDate AND startTime <= :endDate ORDER BY startTime DESC")
    fun getSessionsInRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<SleepSession>>

    @Query("SELECT * FROM sleep_sessions ORDER BY startTime DESC LIMIT :limit")
    fun getRecentSessions(limit: Int = 7): Flow<List<SleepSession>>

    @Query("SELECT * FROM sleep_sessions WHERE endTime IS NULL ORDER BY startTime DESC LIMIT 1")
    suspend fun getActiveSleepSession(): SleepSession?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: SleepSession): Long

    @Update
    suspend fun updateSession(session: SleepSession)

    @Delete
    suspend fun deleteSession(session: SleepSession)

    @Query("DELETE FROM sleep_sessions")
    suspend fun deleteAllSessions()
}
