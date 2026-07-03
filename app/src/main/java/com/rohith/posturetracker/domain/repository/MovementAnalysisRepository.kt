package com.rohith.posturetracker.domain.repository

import com.rohith.posturetracker.domain.model.Movement
import com.rohith.posturetracker.domain.model.Pose
import kotlinx.coroutines.flow.Flow

/**
 * Domain representation of real-time movement analysis details.
 */
data class MovementAnalysis(
    val currentPose: Pose,
    val frameRate: Int,
    val processingTime: Long
)

/**
 * Repository interface for real-time movement and pose analysis.
 */
interface MovementAnalysisRepository {
    suspend fun savePose(pose: Pose)
    fun getMovementHistory(): Flow<List<Movement>>
    fun startAnalysis(): Flow<MovementAnalysis>
    suspend fun stopAnalysis()
}
