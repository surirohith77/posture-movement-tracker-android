package com.rohith.posturetracker.presentation.viewmodel;

import com.rohith.posturetracker.domain.usecase.AnalyzePostureUseCase;
import com.rohith.posturetracker.domain.usecase.DetectExerciseUseCase;
import com.rohith.posturetracker.domain.usecase.StartRealTimeAnalysisUseCase;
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
public final class RealTimeAnalysisViewModel_Factory implements Factory<RealTimeAnalysisViewModel> {
  private final Provider<StartRealTimeAnalysisUseCase> startRealTimeAnalysisUseCaseProvider;

  private final Provider<AnalyzePostureUseCase> analyzePostureUseCaseProvider;

  private final Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider;

  public RealTimeAnalysisViewModel_Factory(
      Provider<StartRealTimeAnalysisUseCase> startRealTimeAnalysisUseCaseProvider,
      Provider<AnalyzePostureUseCase> analyzePostureUseCaseProvider,
      Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider) {
    this.startRealTimeAnalysisUseCaseProvider = startRealTimeAnalysisUseCaseProvider;
    this.analyzePostureUseCaseProvider = analyzePostureUseCaseProvider;
    this.detectExerciseUseCaseProvider = detectExerciseUseCaseProvider;
  }

  @Override
  public RealTimeAnalysisViewModel get() {
    return newInstance(startRealTimeAnalysisUseCaseProvider.get(), analyzePostureUseCaseProvider.get(), detectExerciseUseCaseProvider.get());
  }

  public static RealTimeAnalysisViewModel_Factory create(
      Provider<StartRealTimeAnalysisUseCase> startRealTimeAnalysisUseCaseProvider,
      Provider<AnalyzePostureUseCase> analyzePostureUseCaseProvider,
      Provider<DetectExerciseUseCase> detectExerciseUseCaseProvider) {
    return new RealTimeAnalysisViewModel_Factory(startRealTimeAnalysisUseCaseProvider, analyzePostureUseCaseProvider, detectExerciseUseCaseProvider);
  }

  public static RealTimeAnalysisViewModel newInstance(
      StartRealTimeAnalysisUseCase startRealTimeAnalysisUseCase,
      AnalyzePostureUseCase analyzePostureUseCase, DetectExerciseUseCase detectExerciseUseCase) {
    return new RealTimeAnalysisViewModel(startRealTimeAnalysisUseCase, analyzePostureUseCase, detectExerciseUseCase);
  }
}
