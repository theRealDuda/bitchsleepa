package com.example.myapplication.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.SleepTrackerDatabase
import com.example.myapplication.data.model.CyclePhase
import com.example.myapplication.data.model.SleepSession
import com.example.myapplication.data.repository.CycleRepository
import com.example.myapplication.data.repository.SleepRepository
import com.example.myapplication.data.repository.SymptomRepository
import com.example.myapplication.data.repository.UserProfileRepository
import com.example.myapplication.domain.InsightsEngine
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Main ViewModel for the Home Dashboard
 * Displays sleep summary, current cycle phase, and quick actions
 */
class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SleepTrackerDatabase.getDatabase(application)
    private val sleepRepository = SleepRepository(database.sleepSessionDao())
    private val cycleRepository = CycleRepository(database.cycleDataDao())
    private val symptomRepository = SymptomRepository(database.symptomDao())
    private val userProfileRepository = UserProfileRepository(database.userProfileDao())
    private val insightsEngine = InsightsEngine()

    // UI State
    data class HomeUiState(
        val lastSleepSession: SleepSession? = null,
        val currentCyclePhase: CyclePhase? = null,
        val cycleDay: Int? = null,
        val recentInsights: List<InsightsEngine.Insight> = emptyList(),
        val isLoading: Boolean = true,
        val activeSleepSession: SleepSession? = null
    )

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // Get active sleep session if any
            val activeSession = sleepRepository.getActiveSleepSession()

            // Combine data from multiple sources
            combine(
                sleepRepository.getRecentSessions(7),
                cycleRepository.allCycleData,
                symptomRepository.getRecentSymptoms(20)
            ) { sleepSessions, cycleData, symptoms ->
                val lastSession = sleepSessions.firstOrNull()
                val todayCycleData = cycleData.firstOrNull { it.date == LocalDate.now() }
                val currentPhase = todayCycleData?.phase
                val cycleDay = todayCycleData?.dayOfCycle

                // Generate insights
                val insights = insightsEngine.generateInsights(
                    recentSleepSessions = sleepSessions,
                    currentCyclePhase = currentPhase,
                    recentSymptoms = symptoms
                )

                HomeUiState(
                    lastSleepSession = lastSession,
                    currentCyclePhase = currentPhase,
                    cycleDay = cycleDay,
                    recentInsights = insights,
                    isLoading = false,
                    activeSleepSession = activeSession
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun startSleepTracking() {
        viewModelScope.launch {
            val sessionId = sleepRepository.startSleepSession()
            loadHomeData() // Refresh to show active session
        }
    }

    fun stopSleepTracking(sleepQualityScore: Float? = null) {
        viewModelScope.launch {
            _uiState.value.activeSleepSession?.let { session ->
                sleepRepository.endSleepSession(session.id, sleepQualityScore)
                loadHomeData() // Refresh to show completed session
            }
        }
    }

    fun refreshData() {
        loadHomeData()
    }
}
