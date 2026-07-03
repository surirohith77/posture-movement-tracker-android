package com.rohith.posturetracker.data.analytics

import com.rohith.posturetracker.domain.model.Movement
import com.rohith.posturetracker.domain.model.MovementType
import java.util.concurrent.TimeUnit

data class PatternSummary(
    val activeDuration: Long,
    val sedentaryDuration: Long,
    val suggestions: List<String>
)

/**
 * Analyzes activity frequency logs to evaluate sedentary patterns and active recovery recommendations.
 */
class MovementPatternAnalyzer {

    fun analyzePatterns(movements: List<Movement>): PatternSummary {
        var activeDuration = 0L
        var sedentaryDuration = 0L

        movements.forEach { movement ->
            if (movement.type == MovementType.SITTING) {
                sedentaryDuration += movement.duration
            } else {
                activeDuration += movement.duration
            }
        }

        val suggestions = mutableListOf<String>()
        val sedentaryHours = TimeUnit.MILLISECONDS.toHours(sedentaryDuration)

        if (sedentaryHours >= 3) {
            suggestions.add("Frequent sitting detected. We recommend taking standing breaks every 30 minutes.")
        } else {
            suggestions.add("Active durations and breaks are well-proportioned today.")
        }

        return PatternSummary(activeDuration, sedentaryDuration, suggestions)
    }
}
