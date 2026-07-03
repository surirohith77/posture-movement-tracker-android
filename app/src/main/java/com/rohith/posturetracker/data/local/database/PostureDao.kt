package com.rohith.posturetracker.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rohith.posturetracker.data.local.database.entity.PostureEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostureDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosture(posture: PostureEntity)

    @Query("SELECT * FROM postures ORDER BY timestamp DESC")
    fun getPostures(): Flow<List<PostureEntity>>

    @Query("SELECT * FROM postures WHERE sessionId = :sessionId ORDER BY timestamp DESC")
    fun getPosturesBySession(sessionId: String): Flow<List<PostureEntity>>

    @Query("DELETE FROM postures")
    suspend fun clearPostures()
}
