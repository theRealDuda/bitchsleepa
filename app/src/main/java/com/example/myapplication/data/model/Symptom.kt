package com.example.myapplication.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

/**
 * Represents symptoms logged by the user
 */
@Entity(tableName = "symptoms")
data class Symptom(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: LocalDateTime,
    val type: SymptomType,
    val severity: Int = 1, // 1-5 scale
    val notes: String? = null
)

/**
 * Types of symptoms that can be tracked
 */
enum class SymptomType(val displayName: String, val emoji: String) {
    BLOATING("Bloating", "🎈"),
    HEADACHE("Headache", "🤕"),
    CRAMPS("Cramps", "😣"),
    NIGHT_SWEATS("Night Sweats", "💦"),
    MOOD_LOW("Low Mood", "😔"),
    MOOD_ANXIOUS("Anxious", "😰"),
    MOOD_IRRITABLE("Irritable", "😤"),
    BREAST_TENDERNESS("Breast Tenderness", "💢"),
    FATIGUE("Fatigue", "😴"),
    INSOMNIA("Insomnia", "🌙"),
    VIVID_DREAMS("Vivid Dreams", "💭"),
    BACK_PAIN("Back Pain", "🔥"),
    NAUSEA("Nausea", "🤢"),
    HOT_FLASHES("Hot Flashes", "🔥");

    companion object {
        fun getByCategory(): Map<String, List<SymptomType>> {
            return mapOf(
                "Physical" to listOf(BLOATING, CRAMPS, BREAST_TENDERNESS, BACK_PAIN, NAUSEA, FATIGUE),
                "Sleep-Related" to listOf(NIGHT_SWEATS, INSOMNIA, VIVID_DREAMS, HOT_FLASHES),
                "Mental/Emotional" to listOf(MOOD_LOW, MOOD_ANXIOUS, MOOD_IRRITABLE, HEADACHE)
            )
        }
    }
}
