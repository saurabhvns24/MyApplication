package com.example.myapplication.data.di;

import com.example.myapplication.data.local.AppDatabase;
import com.example.myapplication.data.local.dao.QueryTicketDao;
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
public final class DatabaseModule_ProvideQueryTicketDaoFactory implements Factory<QueryTicketDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideQueryTicketDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public QueryTicketDao get() {
    return provideQueryTicketDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideQueryTicketDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideQueryTicketDaoFactory(databaseProvider);
  }

  public static QueryTicketDao provideQueryTicketDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideQueryTicketDao(database));
  }
}
