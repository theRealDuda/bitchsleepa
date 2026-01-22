package com.example.myapplication.data.local

import androidx.room.*
import com.example.myapplication.data.model.Symptom
import com.example.myapplication.data.model.SymptomType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

/**
 * Data Access Object for Symptoms
 */
@Dao
interface SymptomDao {

    @Query("SELECT * FROM symptoms ORDER BY timestamp DESC")
    fun getAllSymptoms(): Flow<List<Symptom>>

    @Query("SELECT * FROM symptoms WHERE id = :id")
    suspend fun getSymptomById(id: Long): Symptom?

    @Query("SELECT * FROM symptoms WHERE timestamp >= :startDate AND timestamp <= :endDate ORDER BY timestamp DESC")
    fun getSymptomsInRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<Symptom>>

    @Query("SELECT * FROM symptoms ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentSymptoms(limit: Int = 20): Flow<List<Symptom>>

    @Query("SELECT * FROM symptoms WHERE type = :type ORDER BY timestamp DESC")
    fun getSymptomsByType(type: SymptomType): Flow<List<Symptom>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSymptom(symptom: Symptom): Long

    @Update
    suspend fun updateSymptom(symptom: Symptom)

    @Delete
    suspend fun deleteSymptom(symptom: Symptom)

    @Query("DELETE FROM symptoms")
    suspend fun deleteAllSymptoms()
}
