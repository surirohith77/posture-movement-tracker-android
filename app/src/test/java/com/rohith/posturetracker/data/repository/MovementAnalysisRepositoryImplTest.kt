package com.rohith.posturetracker.data.repository

import com.rohith.posturetracker.data.local.database.PoseDao
import com.rohith.posturetracker.data.local.database.entity.PoseEntity
import com.rohith.posturetracker.domain.model.MovementType
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

/**
 * Unit tests for [MovementAnalysisRepositoryImpl].
 */
class MovementAnalysisRepositoryImplTest {

    private lateinit var repository: MovementAnalysisRepository
    private lateinit var poseDao: PoseDao

    @Before
    fun setUp() {
        poseDao = mock()
        repository = MovementAnalysisRepositoryImpl(poseDao)
    }

    @Test
    fun `savePose should convert pose and insert into Dao`() = runTest {
        // Arrange
        val pose = Pose(keypoints = emptyList(), timestamp = 1000L, confidence = 0.9f)

        // Act
        repository.savePose(pose)

        // Assert
        verify(poseDao, times(1)).insertPose(any())
    }

    @Test
    fun `getMovementHistory when local cache is empty should fallback to default simulated trends`() = runTest {
        // Arrange
        whenever(poseDao.getAllPoses()).thenReturn(flowOf(emptyList()))

        // Act
        val result = repository.getMovementHistory().first()

        // Assert
        assertThat(result).isNotEmpty()
        assertThat(result[0].type).isEqualTo(MovementType.SITTING)
        assertThat(result[0].duration).isGreaterThan(0L)
    }

    @Test
    fun `getMovementHistory when cache is populated should return mapped DB summaries`() = runTest {
        // Arrange
        val dbEntities = listOf(
            PoseEntity("1", 1000L, "[]", 0.9f, null, "session_id")
        )
        whenever(poseDao.getAllPoses()).thenReturn(flowOf(dbEntities))

        // Act
        val result = repository.getMovementHistory().first()

        // Assert
        assertThat(result).hasSize(1)
        assertThat(result[0].type).isEqualTo(MovementType.SITTING)
    }
}
