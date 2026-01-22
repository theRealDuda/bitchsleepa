package com.example.myapplication.data.local

import androidx.room.*
import com.example.myapplication.data.model.CycleData
import com.example.myapplication.data.model.CyclePhase
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/**
 * Data Access Object for Cycle Data
 */
@Dao
interface CycleDataDao {

    @Query("SELECT * FROM cycle_data ORDER BY date DESC")
    fun getAllCycleData(): Flow<List<CycleData>>

    @Query("SELECT * FROM cycle_data WHERE date = :date")
    suspend fun getCycleDataForDate(date: LocalDate): CycleData?

    @Query("SELECT * FROM cycle_data WHERE date >= :startDate AND date <= :endDate ORDER BY date ASC")
    fun getCycleDataInRange(startDate: LocalDate, endDate: LocalDate): Flow<List<CycleData>>

    @Query("SELECT * FROM cycle_data ORDER BY date DESC LIMIT 1")
    suspend fun getLatestCycleData(): CycleData?

    @Query("SELECT * FROM cycle_data WHERE isFlowDay = 1 ORDER BY date DESC LIMIT 1")
    suspend fun getLastPeriodDate(): CycleData?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCycleData(cycleData: CycleData)

    @Update
    suspend fun updateCycleData(cycleData: CycleData)

    @Delete
    suspend fun deleteCycleData(cycleData: CycleData)

    @Query("DELETE FROM cycle_data")
    suspend fun deleteAllCycleData()
}
