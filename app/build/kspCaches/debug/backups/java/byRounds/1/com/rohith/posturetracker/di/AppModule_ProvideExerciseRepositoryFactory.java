package com.rohith.posturetracker.di;

import com.rohith.posturetracker.data.local.database.ExerciseDao;
import com.rohith.posturetracker.domain.repository.ExerciseRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideExerciseRepositoryFactory implements Factory<ExerciseRepository> {
  private final Provider<ExerciseDao> exerciseDaoProvider;

  public AppModule_ProvideExerciseRepositoryFactory(Provider<ExerciseDao> exerciseDaoProvider) {
    this.exerciseDaoProvider = exerciseDaoProvider;
  }

  @Override
  public ExerciseRepository get() {
    return provideExerciseRepository(exerciseDaoProvider.get());
  }

  public static AppModule_ProvideExerciseRepositoryFactory create(
      Provider<ExerciseDao> exerciseDaoProvider) {
    return new AppModule_ProvideExerciseRepositoryFactory(exerciseDaoProvider);
  }

  public static ExerciseRepository provideExerciseRepository(ExerciseDao exerciseDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideExerciseRepository(exerciseDao));
  }
}
