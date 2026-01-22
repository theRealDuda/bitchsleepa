package com.example.myapplication.data.repository

import com.example.myapplication.data.local.SymptomDao
import com.example.myapplication.data.model.Symptom
import com.example.myapplication.data.model.SymptomType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

/**
 * Repository for Symptom tracking
 */
class SymptomRepository(private val symptomDao: SymptomDao) {

    val allSymptoms: Flow<List<Symptom>> = symptomDao.getAllSymptoms()

    fun getRecentSymptoms(limit: Int = 20): Flow<List<Symptom>> {
        return symptomDao.getRecentSymptoms(limit)
    }

    fun getSymptomsInRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<Symptom>> {
        return symptomDao.getSymptomsInRange(startDate, endDate)
    }

    fun getSymptomsByType(type: SymptomType): Flow<List<Symptom>> {
        return symptomDao.getSymptomsByType(type)
    }

    suspend fun logSymptom(type: SymptomType, severity: Int = 1, notes: String? = null): Long {
        val symptom = Symptom(
            timestamp = LocalDateTime.now(),
            type = type,
            severity = severity,
            notes = notes
        )
        return symptomDao.insertSymptom(symptom)
    }

    suspend fun insertSymptom(symptom: Symptom): Long {
        return symptomDao.insertSymptom(symptom)
    }

    suspend fun updateSymptom(symptom: Symptom) {
        symptomDao.updateSymptom(symptom)
    }

    suspend fun deleteSymptom(symptom: Symptom) {
        symptomDao.deleteSymptom(symptom)
    }
}
