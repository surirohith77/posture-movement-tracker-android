package com.rohith.posturetracker.domain.usecase;

import com.rohith.posturetracker.domain.repository.PostureRepository;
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
public final class AnalyzePostureUseCase_Factory implements Factory<AnalyzePostureUseCase> {
  private final Provider<PostureRepository> repositoryProvider;

  public AnalyzePostureUseCase_Factory(Provider<PostureRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AnalyzePostureUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static AnalyzePostureUseCase_Factory create(
      Provider<PostureRepository> repositoryProvider) {
    return new AnalyzePostureUseCase_Factory(repositoryProvider);
  }

  public static AnalyzePostureUseCase newInstance(PostureRepository repository) {
    return new AnalyzePostureUseCase(repository);
  }
}
