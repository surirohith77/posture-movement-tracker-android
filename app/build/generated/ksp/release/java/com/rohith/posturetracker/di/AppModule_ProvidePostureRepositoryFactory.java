package com.rohith.posturetracker.di;

import com.rohith.posturetracker.data.local.database.PostureDao;
import com.rohith.posturetracker.domain.repository.PostureRepository;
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
public final class AppModule_ProvidePostureRepositoryFactory implements Factory<PostureRepository> {
  private final Provider<PostureDao> postureDaoProvider;

  public AppModule_ProvidePostureRepositoryFactory(Provider<PostureDao> postureDaoProvider) {
    this.postureDaoProvider = postureDaoProvider;
  }

  @Override
  public PostureRepository get() {
    return providePostureRepository(postureDaoProvider.get());
  }

  public static AppModule_ProvidePostureRepositoryFactory create(
      Provider<PostureDao> postureDaoProvider) {
    return new AppModule_ProvidePostureRepositoryFactory(postureDaoProvider);
  }

  public static PostureRepository providePostureRepository(PostureDao postureDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePostureRepository(postureDao));
  }
}
