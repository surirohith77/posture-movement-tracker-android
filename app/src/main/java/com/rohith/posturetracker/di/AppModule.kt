package com.rohith.posturetracker.di

import android.content.Context
import androidx.room.Room
import com.rohith.posturetracker.data.local.database.AppDatabase
import com.rohith.posturetracker.data.local.database.ExerciseDao
import com.rohith.posturetracker.data.local.database.PoseDao
import com.rohith.posturetracker.data.local.database.PostureDao
import com.rohith.posturetracker.data.repository.ExerciseRepositoryImpl
import com.rohith.posturetracker.data.repository.MovementAnalysisRepositoryImpl
import com.rohith.posturetracker.data.repository.PostureRepositoryImpl
import com.rohith.posturetracker.domain.repository.ExerciseRepository
import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository
import com.rohith.posturetracker.domain.repository.PostureRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt Module providing database and repository bindings.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun providePoseDao(db: AppDatabase): PoseDao = db.poseDao

    @Provides
    @Singleton
    fun provideExerciseDao(db: AppDatabase): ExerciseDao = db.exerciseDao

    @Provides
    @Singleton
    fun providePostureDao(db: AppDatabase): PostureDao = db.postureDao

    @Provides
    @Singleton
    fun provideMovementAnalysisRepository(
        poseDao: PoseDao
    ): MovementAnalysisRepository {
        return MovementAnalysisRepositoryImpl(poseDao)
    }

    @Provides
    @Singleton
    fun provideExerciseRepository(
        exerciseDao: ExerciseDao
    ): ExerciseRepository {
        return ExerciseRepositoryImpl(exerciseDao)
    }

    @Provides
    @Singleton
    fun providePostureRepository(
        postureDao: PostureDao
    ): PostureRepository {
        return PostureRepositoryImpl(postureDao)
    }
}
