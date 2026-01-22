package com.example.myapplication.data.repository

import com.example.myapplication.data.local.CycleDataDao
import com.example.myapplication.data.model.CycleData
import com.example.myapplication.data.model.CyclePhase
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * Repository for Menstrual Cycle data
 * Handles cycle tracking and phase predictions
 */
class CycleRepository(private val cycleDataDao: CycleDataDao) {

    val allCycleData: Flow<List<CycleData>> = cycleDataDao.getAllCycleData()

    suspend fun getCycleDataForDate(date: LocalDate): CycleData? {
        return cycleDataDao.getCycleDataForDate(date)
    }

    fun getCycleDataInRange(startDate: LocalDate, endDate: LocalDate): Flow<List<CycleData>> {
        return cycleDataDao.getCycleDataInRange(startDate, endDate)
    }

    suspend fun getLatestCycleData(): CycleData? {
        return cycleDataDao.getLatestCycleData()
    }

    suspend fun getLastPeriodStartDate(): LocalDate? {
        return cycleDataDao.getLastPeriodDate()?.date
    }

    suspend fun getCurrentCyclePhase(): CyclePhase? {
        return getLatestCycleData()?.phase
    }

    suspend fun insertCycleData(cycleData: CycleData) {
        cycleDataDao.insertCycleData(cycleData)
    }

    suspend fun updateCycleData(cycleData: CycleData) {
        cycleDataDao.updateCycleData(cycleData)
    }

    /**
     * Calculate and predict cycle phase for a given date based on last period
     * This is a simplified calculation - a production app would use more sophisticated algorithms
     */
    suspend fun calculateCyclePhase(date: LocalDate, lastPeriodDate: LocalDate, cycleLength: Int = 28): CyclePhase {
        val daysSinceLastPeriod = ChronoUnit.DAYS.between(lastPeriodDate, date).toInt()
        val dayOfCycle = (daysSinceLastPeriod % cycleLength) + 1

        return when (dayOfCycle) {
            in 1..5 -> CyclePhase.MENSTRUAL
            in 6..13 -> CyclePhase.FOLLICULAR
            in 14..16 -> CyclePhase.OVULATORY
            else -> CyclePhase.LUTEAL
        }
    }

    /**
     * Auto-populate cycle data for a date range based on last period
     */
    suspend fun populateCycleData(
        lastPeriodDate: LocalDate,
        periodLength: Int = 5,
        cycleLength: Int = 28,
        daysToPopulate: Int = 90
    ) {
        for (i in 0 until daysToPopulate) {
            val currentDate = lastPeriodDate.plusDays(i.toLong())
            val daysSinceLastPeriod = ChronoUnit.DAYS.between(lastPeriodDate, currentDate).toInt()
            val dayOfCycle = (daysSinceLastPeriod % cycleLength) + 1
            val isFlowDay = dayOfCycle <= periodLength

            val phase = calculateCyclePhase(currentDate, lastPeriodDate, cycleLength)

            val cycleData = CycleData(
                date = currentDate,
                phase = phase,
                dayOfCycle = dayOfCycle,
                isFlowDay = isFlowDay
            )

            insertCycleData(cycleData)
        }
    }
}
