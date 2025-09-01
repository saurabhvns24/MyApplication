package com.example.myapplication.data.di;

import com.example.myapplication.data.mapper.MetalPriceMapper;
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
public final class MapperModule_ProvideMetalPriceMapperFactory implements Factory<MetalPriceMapper> {
  @Override
  public MetalPriceMapper get() {
    return provideMetalPriceMapper();
  }

  public static MapperModule_ProvideMetalPriceMapperFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MetalPriceMapper provideMetalPriceMapper() {
    return Preconditions.checkNotNullFromProvides(MapperModule.INSTANCE.provideMetalPriceMapper());
  }

  private static final class InstanceHolder {
    private static final MapperModule_ProvideMetalPriceMapperFactory INSTANCE = new MapperModule_ProvideMetalPriceMapperFactory();
  }
}
