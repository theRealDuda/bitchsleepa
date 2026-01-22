package com.example.myapplication.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.SleepTrackerDatabase
import com.example.myapplication.data.model.SymptomType
import com.example.myapplication.data.repository.SymptomRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for Symptom Logging screen
 */
class SymptomLogViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SleepTrackerDatabase.getDatabase(application)
    private val symptomRepository = SymptomRepository(database.symptomDao())

    fun logSymptom(type: SymptomType, severity: Int, notes: String?) {
        viewModelScope.launch {
            symptomRepository.logSymptom(type, severity, notes)
        }
    }
}
