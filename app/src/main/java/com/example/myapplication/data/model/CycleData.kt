package com.example.myapplication.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * Represents menstrual cycle tracking data
 */
@Entity(tableName = "cycle_data")
data class CycleData(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: LocalDate,
    val phase: CyclePhase,
    val dayOfCycle: Int, // Day 1 = first day of period
    val isFlowDay: Boolean = false,
    val flowIntensity: FlowIntensity? = null
)

/**
 * Menstrual cycle phases
 */
enum class CyclePhase {
    MENSTRUAL,      // Days 1-5 (typically)
    FOLLICULAR,     // Days 6-13
    OVULATORY,      // Days 14-16
    LUTEAL;         // Days 17-28

    fun getDisplayName(): String = when (this) {
        MENSTRUAL -> "Menstrual"
        FOLLICULAR -> "Follicular"
        OVULATORY -> "Ovulatory"
        LUTEAL -> "Luteal"
    }

    fun getDescription(): String = when (this) {
        MENSTRUAL -> "Your period - progesterone and estrogen are low. Sleep may be lighter."
        FOLLICULAR -> "Energy building phase - estrogen rising. Sleep quality often improves."
        OVULATORY -> "Peak fertility - estrogen peaks. Generally good sleep, higher energy."
        LUTEAL -> "Pre-menstrual phase - progesterone high, can cause night sweats and restless sleep."
    }
}

enum class FlowIntensity {
    SPOTTING,
    LIGHT,
    MEDIUM,
    HEAVY
}
