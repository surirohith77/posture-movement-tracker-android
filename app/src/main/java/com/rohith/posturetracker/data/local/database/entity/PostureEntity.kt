package com.rohith.posturetracker.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a logged posture analysis evaluation.
 */
@Entity(tableName = "postures")
data class PostureEntity(
    @PrimaryKey val id: String,
    val timestamp: Long,
    val posture: String,
    val deviationScore: Float,
    val recommendation: String,
    val sessionId: String
)
