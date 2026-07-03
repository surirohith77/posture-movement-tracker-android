package com.rohith.posturetracker.domain.model

/**
 * Domain model representing a posture evaluation.
 */
data class PostureAnalysis(
    val id: String,
    val timestamp: Long,
    val posture: PostureType,
    val deviationScore: Float, // 0 = perfect, 100 = worst deviation
    val recommendation: String,
    val sessionId: String
)

enum class PostureType {
    GOOD,
    SLOUCHING,
    LEANING_LEFT,
    LEANING_RIGHT,
    UNKNOWN
}
