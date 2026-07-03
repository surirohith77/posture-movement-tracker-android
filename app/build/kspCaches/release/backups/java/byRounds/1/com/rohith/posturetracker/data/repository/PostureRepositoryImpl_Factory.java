package com.rohith.posturetracker.data.repository;

import com.rohith.posturetracker.data.local.database.PostureDao;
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
public final class PostureRepositoryImpl_Factory implements Factory<PostureRepositoryImpl> {
  private final Provider<PostureDao> postureDaoProvider;

  public PostureRepositoryImpl_Factory(Provider<PostureDao> postureDaoProvider) {
    this.postureDaoProvider = postureDaoProvider;
  }

  @Override
  public PostureRepositoryImpl get() {
    return newInstance(postureDaoProvider.get());
  }

  public static PostureRepositoryImpl_Factory create(Provider<PostureDao> postureDaoProvider) {
    return new PostureRepositoryImpl_Factory(postureDaoProvider);
  }

  public static PostureRepositoryImpl newInstance(PostureDao postureDao) {
    return new PostureRepositoryImpl(postureDao);
  }
}
