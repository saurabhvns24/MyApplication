package com.example.myapplication.data.repository;

import com.example.myapplication.data.datasource.MetalPriceDataSource;
import com.example.myapplication.data.local.dao.MetalPriceDao;
import com.example.myapplication.data.mapper.MetalPriceMapper;
import com.example.myapplication.data.remote.service.MetalPriceService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
    "KotlinInternalInJava"
})
public final class MetalPriceRepositoryImpl_Factory implements Factory<MetalPriceRepositoryImpl> {
  private final Provider<MetalPriceService> metalPriceServiceProvider;

  private final Provider<MetalPriceDao> metalPriceDaoProvider;

  private final Provider<MetalPriceMapper> metalPriceMapperProvider;

  private final Provider<MetalPriceDataSource> metalPriceDataSourceProvider;

  public MetalPriceRepositoryImpl_Factory(Provider<MetalPriceService> metalPriceServiceProvider,
      Provider<MetalPriceDao> metalPriceDaoProvider,
      Provider<MetalPriceMapper> metalPriceMapperProvider,
      Provider<MetalPriceDataSource> metalPriceDataSourceProvider) {
    this.metalPriceServiceProvider = metalPriceServiceProvider;
    this.metalPriceDaoProvider = metalPriceDaoProvider;
    this.metalPriceMapperProvider = metalPriceMapperProvider;
    this.metalPriceDataSourceProvider = metalPriceDataSourceProvider;
  }

  @Override
  public MetalPriceRepositoryImpl get() {
    return newInstance(metalPriceServiceProvider.get(), metalPriceDaoProvider.get(), metalPriceMapperProvider.get(), metalPriceDataSourceProvider.get());
  }

  public static MetalPriceRepositoryImpl_Factory create(
      Provider<MetalPriceService> metalPriceServiceProvider,
      Provider<MetalPriceDao> metalPriceDaoProvider,
      Provider<MetalPriceMapper> metalPriceMapperProvider,
      Provider<MetalPriceDataSource> metalPriceDataSourceProvider) {
    return new MetalPriceRepositoryImpl_Factory(metalPriceServiceProvider, metalPriceDaoProvider, metalPriceMapperProvider, metalPriceDataSourceProvider);
  }

  public static MetalPriceRepositoryImpl newInstance(MetalPriceService metalPriceService,
      MetalPriceDao metalPriceDao, MetalPriceMapper metalPriceMapper,
      MetalPriceDataSource metalPriceDataSource) {
    return new MetalPriceRepositoryImpl(metalPriceService, metalPriceDao, metalPriceMapper, metalPriceDataSource);
  }
}
