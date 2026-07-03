package com.rohith.posturetracker.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rohith.posturetracker.data.local.database.entity.ExerciseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercise(exercise: ExerciseEntity)

    @Query("SELECT * FROM exercises ORDER BY timestamp DESC")
    fun getExercises(): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE type = :type ORDER BY timestamp DESC")
    fun getExercisesByType(type: String): Flow<List<ExerciseEntity>>

    @Query("DELETE FROM exercises")
    suspend fun clearExercises()
}
