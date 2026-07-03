package com.rohith.posturetracker.domain.model

/**
 * Domain model representing user activity or general body movement trends.
 */
data class Movement(
    val type: MovementType,
    val duration: Long, // Duration in milliseconds
    val qualityScore: Float, // Range: 0.0 - 100.0
    val timestamp: Long
)

enum class MovementType {
    SITTING,
    STANDING,
    WALKING,
    EXERCISING,
    UNKNOWN
}
