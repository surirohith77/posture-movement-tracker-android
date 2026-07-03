package com.rohith.posturetracker.domain.model

/**
 * Domain model representing an exercise session.
 */
data class ExerciseSession(
    val id: String,
    val startTime: Long,
    val endTime: Long,
    val duration: Long, // in milliseconds
    val exercisesPerformed: List<DetectedExercise>,
    val averageFormScore: Float
)

/**
 * Domain model representing an individual exercise performance within a session.
 */
data class DetectedExercise(
    val id: String,
    val sessionId: String,
    val type: ExerciseType,
    val reps: Int,
    val duration: Long, // in milliseconds
    val formScore: Float, // 0 - 100
    val timestamp: Long
)

/**
 * Aggregate stats for a specific exercise type.
 */
data class ExerciseStats(
    val exerciseType: ExerciseType,
    val totalSessions: Int,
    val totalReps: Int,
    val averageFormScore: Float,
    val totalDuration: Long
)

enum class ExerciseType {
    SQUAT,
    PUSHUP,
    PLANK,
    JUMPING_JACKS,
    UNKNOWN
}
