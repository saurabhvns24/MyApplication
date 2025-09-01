package com.example.myapplication.domain.usecase.metalprice;

import com.example.myapplication.domain.repository.MetalPriceRepository;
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
    "KotlinInternalInJava"
})
public final class FetchMetalPricesUseCase_Factory implements Factory<FetchMetalPricesUseCase> {
  private final Provider<MetalPriceRepository> metalPriceRepositoryProvider;

  public FetchMetalPricesUseCase_Factory(
      Provider<MetalPriceRepository> metalPriceRepositoryProvider) {
    this.metalPriceRepositoryProvider = metalPriceRepositoryProvider;
  }

  @Override
  public FetchMetalPricesUseCase get() {
    return newInstance(metalPriceRepositoryProvider.get());
  }

  public static FetchMetalPricesUseCase_Factory create(
      Provider<MetalPriceRepository> metalPriceRepositoryProvider) {
    return new FetchMetalPricesUseCase_Factory(metalPriceRepositoryProvider);
  }

  public static FetchMetalPricesUseCase newInstance(MetalPriceRepository metalPriceRepository) {
    return new FetchMetalPricesUseCase(metalPriceRepository);
  }
}
