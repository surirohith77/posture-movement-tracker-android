package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.repository.PostureRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case to analyze user posture from a given pose and fetch posture statistics.
 */
class AnalyzePostureUseCase @Inject constructor(
    private val repository: PostureRepository
) {
    suspend operator fun invoke(pose: Pose): PostureAnalysis {
        return repository.analyzePosture(pose)
    }

    fun getHistory(): Flow<List<PostureAnalysis>> {
        return repository.getPostureHistory()
    }

    fun getLiveScore(): Flow<Float> {
        return repository.calculatePostureScore()
    }
}
