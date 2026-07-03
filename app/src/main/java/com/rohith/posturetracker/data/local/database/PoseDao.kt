package com.rohith.posturetracker.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rohith.posturetracker.data.local.database.entity.PoseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PoseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPose(pose: PoseEntity)

    @Query("SELECT * FROM poses WHERE sessionId = :sessionId ORDER BY timestamp ASC")
    fun getPosesBySession(sessionId: String): Flow<List<PoseEntity>>

    @Query("SELECT * FROM poses ORDER BY timestamp ASC")
    fun getAllPoses(): Flow<List<PoseEntity>>

    @Query("DELETE FROM poses")
    suspend fun clearPoses()
}
