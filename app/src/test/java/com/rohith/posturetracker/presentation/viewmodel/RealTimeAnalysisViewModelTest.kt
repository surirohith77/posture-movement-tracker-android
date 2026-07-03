package com.rohith.posturetracker.presentation.viewmodel

import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.model.PostureType
import com.rohith.posturetracker.domain.repository.MovementAnalysis
import com.rohith.posturetracker.domain.usecase.AnalyzePostureUseCase
import com.rohith.posturetracker.domain.usecase.DetectExerciseUseCase
import com.rohith.posturetracker.domain.usecase.StartRealTimeAnalysisUseCase
import com.rohith.posturetracker.presentation.state.AnalysisState
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

/**
 * Unit tests for [RealTimeAnalysisViewModel].
 */
@OptIn(ExperimentalCoroutinesApi::class)
class RealTimeAnalysisViewModelTest {

    private lateinit var viewModel: RealTimeAnalysisViewModel
    private lateinit var startRealTimeAnalysisUseCase: StartRealTimeAnalysisUseCase
    private lateinit var analyzePostureUseCase: AnalyzePostureUseCase
    private lateinit var detectExerciseUseCase: DetectExerciseUseCase

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        startRealTimeAnalysisUseCase = mock()
        analyzePostureUseCase = mock()
        detectExerciseUseCase = mock()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init should start real-time tracking and emit processing states when posture is good`() = runTest {
        // Arrange
        val mockPose = Pose(keypoints = emptyList(), timestamp = 1000L, confidence = 0.9f)
        val mockAnalysis = MovementAnalysis(mockPose, 30, 5L)
        val mockPosture = PostureAnalysis("1", 1000L, PostureType.GOOD, deviationScore = 15f, "Good", "session_id")

        whenever(startRealTimeAnalysisUseCase()).thenReturn(flowOf(mockAnalysis))
        whenever(analyzePostureUseCase(any())).thenReturn(mockPosture)

        // Act
        viewModel = RealTimeAnalysisViewModel(
            startRealTimeAnalysisUseCase,
            analyzePostureUseCase,
            detectExerciseUseCase
        )
        val job = launch { viewModel.state.collect {} }

        // Assert initial state is camera initializing before execution
        assertThat(viewModel.state.value).isInstanceOf(AnalysisState.CameraInitializing::class.java)

        advanceUntilIdle()

        // Assert state combines and processes to show metrics
        val state = viewModel.state.value
        assertThat(state).isInstanceOf(AnalysisState.Processing::class.java)
        val processingState = state as AnalysisState.Processing
        assertThat(processingState.frameRate).isEqualTo(30)
        assertThat(processingState.processingTime).isEqualTo(5L)

        job.cancel()
    }

    @Test
    fun `when posture deviation exceeds alert boundary should emit PostureAlert state`() = runTest {
        // Arrange
        val mockPose = Pose(keypoints = emptyList(), timestamp = 1000L, confidence = 0.9f)
        val mockAnalysis = MovementAnalysis(mockPose, 30, 5L)
        val mockPosture = PostureAnalysis("1", 1000L, PostureType.SLOUCHING, deviationScore = 55f, "Forward head drift. Pull your shoulders back.", "session_id")

        whenever(startRealTimeAnalysisUseCase()).thenReturn(flowOf(mockAnalysis))
        whenever(analyzePostureUseCase(any())).thenReturn(mockPosture)

        // Act
        viewModel = RealTimeAnalysisViewModel(
            startRealTimeAnalysisUseCase,
            analyzePostureUseCase,
            detectExerciseUseCase
        )
        val job = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        // Assert state transitions to PostureAlert due to 55f deviation
        val state = viewModel.state.value
        assertThat(state).isInstanceOf(AnalysisState.PostureAlert::class.java)
        val alertState = state as AnalysisState.PostureAlert
        assertThat(alertState.alert.type).isEqualTo(PostureType.SLOUCHING)
        assertThat(alertState.alert.recommendation).contains("Forward head drift")

        job.cancel()
    }
}
