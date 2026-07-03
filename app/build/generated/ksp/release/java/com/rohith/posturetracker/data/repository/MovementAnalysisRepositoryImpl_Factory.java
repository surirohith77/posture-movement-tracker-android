package com.rohith.posturetracker.data.repository;

import com.rohith.posturetracker.data.local.database.PoseDao;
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
public final class MovementAnalysisRepositoryImpl_Factory implements Factory<MovementAnalysisRepositoryImpl> {
  private final Provider<PoseDao> poseDaoProvider;

  public MovementAnalysisRepositoryImpl_Factory(Provider<PoseDao> poseDaoProvider) {
    this.poseDaoProvider = poseDaoProvider;
  }

  @Override
  public MovementAnalysisRepositoryImpl get() {
    return newInstance(poseDaoProvider.get());
  }

  public static MovementAnalysisRepositoryImpl_Factory create(Provider<PoseDao> poseDaoProvider) {
    return new MovementAnalysisRepositoryImpl_Factory(poseDaoProvider);
  }

  public static MovementAnalysisRepositoryImpl newInstance(PoseDao poseDao) {
    return new MovementAnalysisRepositoryImpl(poseDao);
  }
}
