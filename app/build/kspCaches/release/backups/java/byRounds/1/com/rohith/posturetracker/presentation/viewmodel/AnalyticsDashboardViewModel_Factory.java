package com.rohith.posturetracker.presentation.viewmodel;

import com.rohith.posturetracker.domain.usecase.DetectExerciseUseCase;
import com.rohith.posturetracker.domain.usecase.GetMovementInsightsUseCase;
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
public final class AnalyticsDashboardViewModel_Factory implements Factory<AnalyticsDashboardViewModel> {
  private final Provider<GetMovementInsightsUseCase> getMovementInsightsUseCaseProvider;

  private final Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider;

  public AnalyticsDashboardViewModel_Factory(
      Provider<GetMovementInsightsUseCase> getMovementInsightsUseCaseProvider,
      Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider) {
    this.getMovementInsightsUseCaseProvider = getMovementInsightsUseCaseProvider;
    this.detectExerciseUseCaseProvider = detectExerciseUseCaseProvider;
  }

  @Override
  public AnalyticsDashboardViewModel get() {
    return newInstance(getMovementInsightsUseCaseProvider.get(), detectExerciseUseCaseProvider.get());
  }

  public static AnalyticsDashboardViewModel_Factory create(
      Provider<GetMovementInsightsUseCase> getMovementInsightsUseCaseProvider,
      Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider) {
    return new AnalyticsDashboardViewModel_Factory(getMovementInsightsUseCaseProvider, detectExerciseUseCaseProvider);
  }

  public static AnalyticsDashboardViewModel newInstance(
      GetMovementInsightsUseCase getMovementInsightsUseCase,
      DetectExerciseUseCase detectExerciseUseCase) {
    return new AnalyticsDashboardViewModel(getMovementInsightsUseCase, detectExerciseUseCase);
  }
}
