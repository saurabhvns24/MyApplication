package com.example.myapplication.data.di;

import com.example.myapplication.data.mapper.UserMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "KotlinInternalInJava"
})
public final class MapperModule_ProvideUserMapperFactory implements Factory<UserMapper> {
  @Override
  public UserMapper get() {
    return provideUserMapper();
  }

  public static MapperModule_ProvideUserMapperFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static UserMapper provideUserMapper() {
    return Preconditions.checkNotNullFromProvides(MapperModule.INSTANCE.provideUserMapper());
  }

  private static final class InstanceHolder {
    private static final MapperModule_ProvideUserMapperFactory INSTANCE = new MapperModule_ProvideUserMapperFactory();
  }
}
