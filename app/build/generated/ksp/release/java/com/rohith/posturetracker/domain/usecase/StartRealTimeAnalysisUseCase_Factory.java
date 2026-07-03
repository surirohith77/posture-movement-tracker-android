package com.rohith.posturetracker.domain.usecase;

import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository;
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
public final class StartRealTimeAnalysisUseCase_Factory implements Factory<StartRealTimeAnalysisUseCase> {
  private final Provider<MovementAnalysisRepository> repositoryProvider;

  public StartRealTimeAnalysisUseCase_Factory(
      Provider<MovementAnalysisRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public StartRealTimeAnalysisUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static StartRealTimeAnalysisUseCase_Factory create(
      Provider<MovementAnalysisRepository> repositoryProvider) {
    return new StartRealTimeAnalysisUseCase_Factory(repositoryProvider);
  }

  public static StartRealTimeAnalysisUseCase newInstance(MovementAnalysisRepository repository) {
    return new StartRealTimeAnalysisUseCase(repository);
  }
}
