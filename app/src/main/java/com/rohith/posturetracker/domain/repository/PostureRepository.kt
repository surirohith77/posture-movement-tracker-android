package com.rohith.posturetracker.domain.repository

import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for managing posture analysis and histories.
 */
interface PostureRepository {
    suspend fun analyzePosture(pose: Pose): PostureAnalysis
    fun getPostureHistory(): Flow<List<PostureAnalysis>>
    fun calculatePostureScore(): Flow<Float>
}
