package com.example.myapplication.data.di;

import com.example.myapplication.data.local.AppDatabase;
import com.example.myapplication.data.local.dao.MetalPriceDao;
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
    "KotlinInternalInJava"
})
public final class DatabaseModule_ProvideMetalPriceDaoFactory implements Factory<MetalPriceDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideMetalPriceDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MetalPriceDao get() {
    return provideMetalPriceDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideMetalPriceDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideMetalPriceDaoFactory(databaseProvider);
  }

  public static MetalPriceDao provideMetalPriceDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMetalPriceDao(database));
  }
}
