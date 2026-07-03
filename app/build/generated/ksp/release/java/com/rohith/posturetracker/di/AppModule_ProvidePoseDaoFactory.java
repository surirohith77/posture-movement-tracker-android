package com.rohith.posturetracker.di;

import com.rohith.posturetracker.data.local.database.AppDatabase;
import com.rohith.posturetracker.data.local.database.PoseDao;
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
public final class AppModule_ProvidePoseDaoFactory implements Factory<PoseDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvidePoseDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PoseDao get() {
    return providePoseDao(dbProvider.get());
  }

  public static AppModule_ProvidePoseDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvidePoseDaoFactory(dbProvider);
  }

  public static PoseDao providePoseDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePoseDao(db));
  }
}
