package com.rohith.posturetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rohith.posturetracker.domain.usecase.AnalyzePostureUseCase
import com.rohith.posturetracker.domain.usecase.DetectExerciseUseCase
import com.rohith.posturetracker.domain.usecase.StartRealTimeAnalysisUseCase
import com.rohith.posturetracker.presentation.state.AnalysisEvent
import com.rohith.posturetracker.presentation.state.AnalysisState
import com.rohith.posturetracker.presentation.state.PostureWarning
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * ViewModel orchestrating real-time camera analytics, posture warning alerts, and exercise detection.
 */
@HiltViewModel
class RealTimeAnalysisViewModel @Inject constructor(
    private val startRealTimeAnalysisUseCase: StartRealTimeAnalysisUseCase,
    private val analyzePostureUseCase: AnalyzePostureUseCase,
    private val detectExerciseUseCase: DetectExerciseUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<AnalysisState>(AnalysisState.Initializing)
    val state: StateFlow<AnalysisState> = _state.asStateFlow()

    private var analysisJob: Job? = null
    private var trackingExerciseType: String? = null

    init {
        startRealTimeAnalysis()
    }

    fun onEvent(event: AnalysisEvent) {
        when (event) {
            is AnalysisEvent.StartAnalysis -> startRealTimeAnalysis()
            is AnalysisEvent.StopAnalysis -> stopRealTimeAnalysis()
            is AnalysisEvent.SwitchCamera -> {
                // Delegated via controller in view
            }
            is AnalysisEvent.SetExerciseMode -> {
                trackingExerciseType = event.exerciseType
            }
            is AnalysisEvent.CalibratePosture -> calibratePosture()
        }
    }

    fun startRealTimeAnalysis() {
        _state.value = AnalysisState.CameraInitializing
        analysisJob?.cancel()

        analysisJob = startRealTimeAnalysisUseCase()
            .onEach { analysis ->
                val postureAnalysis = analyzePostureUseCase(analysis.currentPose)

                if (postureAnalysis.deviationScore > 40f) {
                    _state.value = AnalysisState.PostureAlert(
                        PostureWarning(
                            type = postureAnalysis.posture,
                            deviationScore = postureAnalysis.deviationScore,
                            recommendation = postureAnalysis.recommendation,
                            timestamp = postureAnalysis.timestamp
                        )
                    )
                } else {
                    _state.value = AnalysisState.Processing(
                        currentPose = analysis.currentPose,
                        frameRate = analysis.frameRate,
                        processingTime = analysis.processingTime
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun stopRealTimeAnalysis() {
        analysisJob?.cancel()
        _state.value = AnalysisState.Ready
    }

    fun calibratePosture() {
        // TODO: Implement coordinate threshold offsets based on initial calibration capture
    }

    override fun onCleared() {
        super.onCleared()
        analysisJob?.cancel()
    }
}
