package com.rohith.posturetracker.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rohith.posturetracker.data.local.database.entity.ExerciseEntity
import com.rohith.posturetracker.data.local.database.entity.PoseEntity
import com.rohith.posturetracker.data.local.database.entity.PostureEntity

/**
 * Main Room Database configuration class.
 */
@Database(
    entities = [
        PoseEntity::class,
        ExerciseEntity::class,
        PostureEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val poseDao: PoseDao
    abstract val exerciseDao: ExerciseDao
    abstract val postureDao: PostureDao

    companion object {
        const val DATABASE_NAME = "health_tracker_db"
    }
}
