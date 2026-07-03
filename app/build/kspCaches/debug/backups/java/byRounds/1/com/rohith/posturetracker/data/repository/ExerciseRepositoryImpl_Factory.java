package com.rohith.posturetracker.data.repository;

import com.rohith.posturetracker.data.local.database.ExerciseDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class ExerciseRepositoryImpl_Factory implements Factory<ExerciseRepositoryImpl> {
  private final Provider<ExerciseDao> exerciseDaoProvider;

  public ExerciseRepositoryImpl_Factory(Provider<ExerciseDao> exerciseDaoProvider) {
    this.exerciseDaoProvider = exerciseDaoProvider;
  }

  @Override
  public ExerciseRepositoryImpl get() {
    return newInstance(exerciseDaoProvider.get());
  }

  public static ExerciseRepositoryImpl_Factory create(Provider<ExerciseDao> exerciseDaoProvider) {
    return new ExerciseRepositoryImpl_Factory(exerciseDaoProvider);
  }

  public static ExerciseRepositoryImpl newInstance(ExerciseDao exerciseDao) {
    return new ExerciseRepositoryImpl(exerciseDao);
  }
}
