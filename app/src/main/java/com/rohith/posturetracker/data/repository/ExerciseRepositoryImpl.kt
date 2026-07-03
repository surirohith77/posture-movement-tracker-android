package com.rohith.posturetracker.data.repository

import com.rohith.posturetracker.data.local.database.ExerciseDao
import com.rohith.posturetracker.data.mapper.toDetectedExercise
import com.rohith.posturetracker.data.mapper.toExerciseEntity
import com.rohith.posturetracker.domain.model.ExerciseSession
import com.rohith.posturetracker.domain.model.ExerciseStats
import com.rohith.posturetracker.domain.model.ExerciseType
import com.rohith.posturetracker.domain.repository.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of the [ExerciseRepository] interface.
 */
class ExerciseRepositoryImpl @Inject constructor(
    private val exerciseDao: ExerciseDao
) : ExerciseRepository {

    override suspend fun saveExerciseSession(session: ExerciseSession) {
        session.exercisesPerformed.forEach { exercise ->
            exerciseDao.insertExercise(exercise.toExerciseEntity())
        }
    }

    override fun getExerciseSessions(): Flow<List<ExerciseSession>> {
        return exerciseDao.getExercises().map { entities ->
            val groups = entities.groupBy { it.sessionId }
            groups.map { (sessionId, exerciseEntities) ->
                val exercises = exerciseEntities.map { it.toDetectedExercise() }
                val start = exercises.minOfOrNull { it.timestamp } ?: 0L
                val end = exercises.maxOfOrNull { it.timestamp } ?: 0L
                val avgScore = if (exercises.isNotEmpty()) exercises.map { it.formScore }.average().toFloat() else 0f
                
                ExerciseSession(
                    id = sessionId,
                    startTime = start,
                    endTime = end,
                    duration = (end - start).coerceAtLeast(0L),
                    exercisesPerformed = exercises,
                    averageFormScore = avgScore
                )
            }
        }
    }

    override fun getExerciseStats(exerciseType: String): Flow<ExerciseStats> {
        return exerciseDao.getExercisesByType(exerciseType).map { entities ->
            val exercises = entities.map { it.toDetectedExercise() }
            val type = try {
                ExerciseType.valueOf(exerciseType)
            } catch (e: Exception) {
                ExerciseType.UNKNOWN
            }
            
            val totalReps = exercises.sumOf { it.reps }
            val avgScore = if (exercises.isNotEmpty()) exercises.map { it.formScore }.average().toFloat() else 0f
            val totalDuration = exercises.sumOf { it.duration }
            val totalSessions = exercises.map { it.sessionId }.distinct().size
            
            ExerciseStats(
                exerciseType = type,
                totalSessions = totalSessions,
                totalReps = totalReps,
                averageFormScore = avgScore,
                totalDuration = totalDuration
            )
        }
    }
}
