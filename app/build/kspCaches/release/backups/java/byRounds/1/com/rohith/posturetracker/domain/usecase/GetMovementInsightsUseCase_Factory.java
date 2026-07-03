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
public final class GetMovementInsightsUseCase_Factory implements Factory<GetMovementInsightsUseCase> {
  private final Provider<MovementAnalysisRepository> repositoryProvider;

  public GetMovementInsightsUseCase_Factory(
      Provider<MovementAnalysisRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetMovementInsightsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetMovementInsightsUseCase_Factory create(
      Provider<MovementAnalysisRepository> repositoryProvider) {
    return new GetMovementInsightsUseCase_Factory(repositoryProvider);
  }

  public static GetMovementInsightsUseCase newInstance(MovementAnalysisRepository repository) {
    return new GetMovementInsightsUseCase(repository);
  }
}
