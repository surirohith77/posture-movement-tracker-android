package com.rohith.posturetracker.presentation.state

/**
 * Sealed events representing user interactions on the Real-time Analysis Screen.
 */
sealed class AnalysisEvent {
    object StartAnalysis : AnalysisEvent()
    object StopAnalysis : AnalysisEvent()
    object SwitchCamera : AnalysisEvent()
    data class SetExerciseMode(val exerciseType: String) : AnalysisEvent()
    object CalibratePosture : AnalysisEvent()
}
