package com.rohith.posturetracker.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a logged Pose coordinate sequence.
 */
@Entity(tableName = "poses")
data class PoseEntity(
    @PrimaryKey val id: String,
    val timestamp: Long,
    val landmarks: String, // JSON serialized keypoint landmarks list
    val confidence: Float,
    val exerciseType: String?,
    val sessionId: String
)
