package com.example.myapplication.data.di;

import com.example.myapplication.data.local.AppDatabase;
import com.example.myapplication.data.local.dao.AddressDao;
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
public final class DatabaseModule_ProvideAddressDaoFactory implements Factory<AddressDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideAddressDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AddressDao get() {
    return provideAddressDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideAddressDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideAddressDaoFactory(databaseProvider);
  }

  public static AddressDao provideAddressDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAddressDao(database));
  }
}
