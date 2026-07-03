package com.rohith.posturetracker.data.repository

import com.rohith.posturetracker.data.analytics.PostureAnalyzer
import com.rohith.posturetracker.data.local.database.PostureDao
import com.rohith.posturetracker.data.mapper.toPostureAnalysis
import com.rohith.posturetracker.data.mapper.toPostureEntity
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.repository.PostureRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of the [PostureRepository] interface.
 */
class PostureRepositoryImpl @Inject constructor(
    private val postureDao: PostureDao
) : PostureRepository {

    private val postureAnalyzer = PostureAnalyzer()

    override suspend fun analyzePosture(pose: Pose): PostureAnalysis {
        val analysis = postureAnalyzer.analyzePosture(pose, sessionId = "session_id")
        postureDao.insertPosture(analysis.toPostureEntity())
        return analysis
    }

    override fun getPostureHistory(): Flow<List<PostureAnalysis>> {
        return postureDao.getPostures().map { entities ->
            entities.map { it.toPostureAnalysis() }
        }
    }

    override fun calculatePostureScore(): Flow<Float> {
        return postureDao.getPostures().map { entities ->
            if (entities.isEmpty()) {
                92.0f // Default perfect/good score
            } else {
                val averageDeviation = entities.map { it.deviationScore }.average().toFloat()
                (100f - averageDeviation).coerceIn(0f, 100f)
            }
        }
    }
}
