package com.rohith.posturetracker.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing an exercise occurrence log.
 */
@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey val id: String,
    val sessionId: String,
    val type: String,
    val reps: Int,
    val duration: Long,
    val formScore: Float,
    val timestamp: Long
)
