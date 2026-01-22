package com.example.myapplication.domain

import com.example.myapplication.data.model.CyclePhase
import com.example.myapplication.data.model.SleepSession
import com.example.myapplication.data.model.Symptom
import com.example.myapplication.data.model.SymptomType
import java.time.LocalDate

/**
 * Insights engine that correlates sleep data with menstrual cycle and symptoms
 * This is where the "magic" happens - generating personalized insights
 */
class InsightsEngine {

    /**
     * Represents an insight generated for the user
     */
    data class Insight(
        val title: String,
        val description: String,
        val type: InsightType,
        val actionableAdvice: String? = null
    )

    enum class InsightType {
        CYCLE_CORRELATION,
        SYMPTOM_PATTERN,
        SLEEP_QUALITY,
        RECOMMENDATION
    }

    /**
     * Generate insights based on sleep sessions, cycle phase, and symptoms
     */
    fun generateInsights(
        recentSleepSessions: List<SleepSession>,
        currentCyclePhase: CyclePhase?,
        recentSymptoms: List<Symptom>
    ): List<Insight> {
        val insights = mutableListOf<Insight>()

        // Cycle-related insights
        currentCyclePhase?.let { phase ->
            insights.add(getCyclePhaseInsight(phase, recentSleepSessions))
        }

        // Sleep quality trends
        if (recentSleepSessions.size >= 3) {
            val avgQuality = recentSleepSessions
                .mapNotNull { it.sleepQualityScore }
                .average()

            if (avgQuality < 60) {
                insights.add(
                    Insight(
                        title = "Sleep Quality Needs Attention",
                        description = "Your average sleep quality over the past week is ${avgQuality.toInt()}%. This is lower than optimal.",
                        type = InsightType.SLEEP_QUALITY,
                        actionableAdvice = "Try establishing a consistent bedtime routine and avoiding screens 30 minutes before bed."
                    )
                )
            }
        }

        // Symptom patterns
        val nightSweatsCount = recentSymptoms.count { it.type == SymptomType.NIGHT_SWEATS }
        if (nightSweatsCount >= 3) {
            insights.add(
                Insight(
                    title = "Frequent Night Sweats Detected",
                    description = "You've logged night sweats $nightSweatsCount times recently. This can significantly impact sleep quality.",
                    type = InsightType.SYMPTOM_PATTERN,
                    actionableAdvice = "Keep your bedroom cool (60-67°F), use breathable bedding, and consider discussing with your healthcare provider if this persists."
                )
            )
        }

        // Insomnia patterns
        val insomniaCount = recentSymptoms.count { it.type == SymptomType.INSOMNIA }
        if (insomniaCount >= 2) {
            insights.add(
                Insight(
                    title = "Sleep Onset Challenges",
                    description = "You've reported difficulty falling asleep multiple times this week.",
                    type = InsightType.SYMPTOM_PATTERN,
                    actionableAdvice = "Try progressive muscle relaxation or the 4-7-8 breathing technique before bed."
                )
            )
        }

        return insights
    }

    /**
     * Generate cycle-specific insights
     */
    private fun getCyclePhaseInsight(phase: CyclePhase, recentSessions: List<SleepSession>): Insight {
        val avgDeepSleep = recentSessions
            .mapNotNull { it.deepSleepMinutes }
            .average()
            .takeIf { !it.isNaN() } ?: 0.0

        return when (phase) {
            CyclePhase.MENSTRUAL -> Insight(
                title = "Menstrual Phase Sleep Patterns",
                description = "You're in your menstrual phase. Progesterone and estrogen are at their lowest, which can lead to lighter sleep and more frequent waking.",
                type = InsightType.CYCLE_CORRELATION,
                actionableAdvice = "Be extra gentle with yourself. Consider an earlier bedtime and use heat therapy for cramps before sleep."
            )

            CyclePhase.FOLLICULAR -> Insight(
                title = "Follicular Phase - Optimal Sleep Window",
                description = "You're in your follicular phase! Rising estrogen typically improves sleep quality and energy. Your deep sleep: ${avgDeepSleep.toInt()} min.",
                type = InsightType.CYCLE_CORRELATION,
                actionableAdvice = "This is a great time to tackle challenging workouts or projects - your sleep recovery should be at its best."
            )

            CyclePhase.OVULATORY -> Insight(
                title = "Ovulatory Phase - Peak Energy",
                description = "You're in your ovulatory phase. Estrogen peaks, and most women experience their best sleep quality now.",
                type = InsightType.CYCLE_CORRELATION,
                actionableAdvice = "Maximize this energy window! Your body is primed for both activity and recovery."
            )

            CyclePhase.LUTEAL -> Insight(
                title = "Luteal Phase - Sleep Challenges",
                description = "You're in your luteal phase. Rising progesterone can increase body temperature and cause restless sleep or night sweats.",
                type = InsightType.CYCLE_CORRELATION,
                actionableAdvice = "Keep your room cooler than usual (60-65°F), wear lighter sleepwear, and limit caffeine after noon."
            )
        }
    }

    /**
     * Calculate correlation between cycle phase and sleep quality
     * Returns a simplified correlation score (-1 to 1)
     */
    fun calculateCyclePhaseCorrelation(
        sleepSessions: List<SleepSession>,
        cyclePhase: CyclePhase
    ): Double {
        // Simplified correlation - in production, use more sophisticated statistical analysis
        val phaseSessions = sleepSessions.take(5)
        val avgQuality = phaseSessions
            .mapNotNull { it.sleepQualityScore }
            .average()
            .takeIf { !it.isNaN() } ?: 70.0

        // Different phases have different expected quality baselines
        val expectedQuality = when (cyclePhase) {
            CyclePhase.FOLLICULAR, CyclePhase.OVULATORY -> 75.0
            CyclePhase.MENSTRUAL -> 65.0
            CyclePhase.LUTEAL -> 60.0
        }

        return (avgQuality - expectedQuality) / 100.0
    }
}
