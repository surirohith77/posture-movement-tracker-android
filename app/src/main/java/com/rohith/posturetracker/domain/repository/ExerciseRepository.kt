package com.rohith.posturetracker.domain.repository

import com.rohith.posturetracker.domain.model.ExerciseSession
import com.rohith.posturetracker.domain.model.ExerciseStats
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for managing exercise performance and statistics.
 */
interface ExerciseRepository {
    suspend fun saveExerciseSession(session: ExerciseSession)
    fun getExerciseSessions(): Flow<List<ExerciseSession>>
    fun getExerciseStats(exerciseType: String): Flow<ExerciseStats>
}
