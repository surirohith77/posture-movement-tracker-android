package com.rohith.posturetracker.domain.usecase;

import com.rohith.posturetracker.domain.repository.ExerciseRepository;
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
public final class DetectExerciseUseCase_Factory implements Factory<DetectExerciseUseCase> {
  private final Provider<ExerciseRepository> repositoryProvider;

  public DetectExerciseUseCase_Factory(Provider<ExerciseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DetectExerciseUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static DetectExerciseUseCase_Factory create(
      Provider<ExerciseRepository> repositoryProvider) {
    return new DetectExerciseUseCase_Factory(repositoryProvider);
  }

  public static DetectExerciseUseCase newInstance(ExerciseRepository repository) {
    return new DetectExerciseUseCase(repository);
  }
}
