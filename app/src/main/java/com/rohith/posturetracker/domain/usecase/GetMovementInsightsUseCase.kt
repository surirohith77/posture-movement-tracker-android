package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.model.Movement
import com.rohith.posturetracker.domain.model.MovementType
import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Domain model representing movement history aggregates and recommendations.
 */
data class MovementInsights(
    val sedentaryDuration: Long,
    val activeDuration: Long,
    val movementFrequency: Float, // actions logged
    val averageQualityScore: Float,
    val recommendations: List<String>
)

/**
 * Use case that processes raw movement history records to generate daily/weekly summaries and health recommendations.
 */
class GetMovementInsightsUseCase @Inject constructor(
    private val repository: MovementAnalysisRepository
) {
    operator fun invoke(): Flow<MovementInsights> {
        return repository.getMovementHistory().map { movements ->
            var sedentary = 0L
            var active = 0L
            var totalScore = 0.0f
            
            movements.forEach {
                if (it.type == MovementType.SITTING) {
                    sedentary += it.duration
                } else {
                    active += it.duration
                }
                totalScore += it.qualityScore
            }
            
            val avgScore = if (movements.isNotEmpty()) totalScore / movements.size else 0f
            val recommendations = mutableListOf<String>()
            
            if (sedentary > 2 * 3600 * 1000) { // More than 2 hours sitting
                recommendations.add("You've been sitting for over 2 hours. Consider standing up and taking a short stretch.")
            }
            if (avgScore < 70f && movements.isNotEmpty()) {
                recommendations.add("Your posture score indicates deviations. Try aligning your neck and shoulders.")
            }
            if (recommendations.isEmpty()) {
                recommendations.add("Great job! Your movement patterns and posture look highly balanced today.")
            }
            
            MovementInsights(
                sedentaryDuration = sedentary,
                activeDuration = active,
                movementFrequency = movements.size.toFloat(),
                averageQualityScore = avgScore,
                recommendations = recommendations
            )
        }
    }
}
