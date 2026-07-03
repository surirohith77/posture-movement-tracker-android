package com.rohith.posturetracker.presentation.state

import com.rohith.posturetracker.domain.model.DetectedExercise
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureType

data class PostureWarning(
    val type: PostureType,
    val deviationScore: Float,
    val recommendation: String,
    val timestamp: Long
)

/**
 * Sealed states representing the real-time posture analysis view state.
 */
sealed class AnalysisState {
    object Initializing : AnalysisState()
    object CameraInitializing : AnalysisState()
    object Ready : AnalysisState()
    data class Processing(
        val currentPose: Pose,
        val frameRate: Int,
        val processingTime: Long
    ) : AnalysisState()
    data class ExerciseDetected(val exercise: DetectedExercise) : AnalysisState()
    data class PostureAlert(val alert: PostureWarning) : AnalysisState()
    data class Error(val message: String, val throwable: Throwable) : AnalysisState()
}
