package com.rohith.posturetracker.di;

import com.rohith.posturetracker.data.local.database.AppDatabase;
import com.rohith.posturetracker.data.local.database.PostureDao;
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
public final class AppModule_ProvidePostureDaoFactory implements Factory<PostureDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvidePostureDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PostureDao get() {
    return providePostureDao(dbProvider.get());
  }

  public static AppModule_ProvidePostureDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvidePostureDaoFactory(dbProvider);
  }

  public static PostureDao providePostureDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePostureDao(db));
  }
}
