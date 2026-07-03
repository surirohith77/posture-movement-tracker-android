package com.rohith.posturetracker.di;

import com.rohith.posturetracker.data.local.database.PoseDao;
import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository;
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
public final class AppModule_ProvideMovementAnalysisRepositoryFactory implements Factory<MovementAnalysisRepository> {
  private final Provider<PoseDao> poseDaoProvider;

  public AppModule_ProvideMovementAnalysisRepositoryFactory(Provider<PoseDao> poseDaoProvider) {
    this.poseDaoProvider = poseDaoProvider;
  }

  @Override
  public MovementAnalysisRepository get() {
    return provideMovementAnalysisRepository(poseDaoProvider.get());
  }

  public static AppModule_ProvideMovementAnalysisRepositoryFactory create(
      Provider<PoseDao> poseDaoProvider) {
    return new AppModule_ProvideMovementAnalysisRepositoryFactory(poseDaoProvider);
  }

  public static MovementAnalysisRepository provideMovementAnalysisRepository(PoseDao poseDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMovementAnalysisRepository(poseDao));
  }
}
