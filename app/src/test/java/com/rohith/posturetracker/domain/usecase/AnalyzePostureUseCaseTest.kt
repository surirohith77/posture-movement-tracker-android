package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.model.PostureType
import com.rohith.posturetracker.domain.repository.PostureRepository
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

/**
 * Unit tests for [AnalyzePostureUseCase].
 */
class AnalyzePostureUseCaseTest {

    private lateinit var useCase: AnalyzePostureUseCase
    private lateinit var repository: PostureRepository

    @Before
    fun setUp() {
        repository = mock()
        useCase = AnalyzePostureUseCase(repository)
    }

    @Test
    fun `invoke should delegate pose to repository and return analysis results`() = runTest {
        // Arrange
        val mockPose = Pose(keypoints = emptyList(), timestamp = 1000L, confidence = 0.9f)
        val mockAnalysis = PostureAnalysis(
            id = "test_analysis_id",
            timestamp = 1000L,
            posture = PostureType.GOOD,
            deviationScore = 15f,
            recommendation = "Keep it up!",
            sessionId = "session_id"
        )
        whenever(repository.analyzePosture(mockPose)).thenReturn(mockAnalysis)

        // Act
        val result = useCase(mockPose)

        // Assert
        assertThat(result).isEqualTo(mockAnalysis)
        assertThat(result.posture).isEqualTo(PostureType.GOOD)
        assertThat(result.deviationScore).isEqualTo(15f)
    }
}
