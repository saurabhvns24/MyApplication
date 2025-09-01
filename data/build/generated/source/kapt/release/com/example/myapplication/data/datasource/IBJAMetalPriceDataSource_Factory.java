package com.example.myapplication.data.datasource;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class IBJAMetalPriceDataSource_Factory implements Factory<IBJAMetalPriceDataSource> {
  @Override
  public IBJAMetalPriceDataSource get() {
    return newInstance();
  }

  public static IBJAMetalPriceDataSource_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static IBJAMetalPriceDataSource newInstance() {
    return new IBJAMetalPriceDataSource();
  }

  private static final class InstanceHolder {
    private static final IBJAMetalPriceDataSource_Factory INSTANCE = new IBJAMetalPriceDataSource_Factory();
  }
}
