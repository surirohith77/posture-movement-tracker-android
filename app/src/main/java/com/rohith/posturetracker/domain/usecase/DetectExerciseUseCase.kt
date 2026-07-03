package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.model.ExerciseSession
import com.rohith.posturetracker.domain.model.ExerciseStats
import com.rohith.posturetracker.domain.repository.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case to manage exercise sessions, query cumulative exercise statistics, and track form.
 */
class DetectExerciseUseCase @Inject constructor(
    private val repository: ExerciseRepository
) {
    suspend fun saveSession(session: ExerciseSession) {
        repository.saveExerciseSession(session)
    }

    fun getSessions(): Flow<List<ExerciseSession>> {
        return repository.getExerciseSessions()
    }

    fun getStats(exerciseType: String): Flow<ExerciseStats> {
        return repository.getExerciseStats(exerciseType)
    }
}
