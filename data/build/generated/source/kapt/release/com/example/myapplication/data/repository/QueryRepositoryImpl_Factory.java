package com.example.myapplication.data.repository;

import com.example.myapplication.data.local.dao.QueryTicketDao;
import com.example.myapplication.data.remote.service.QueryService;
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
public final class QueryRepositoryImpl_Factory implements Factory<QueryRepositoryImpl> {
  private final Provider<QueryService> queryServiceProvider;

  private final Provider<QueryTicketDao> queryTicketDaoProvider;

  public QueryRepositoryImpl_Factory(Provider<QueryService> queryServiceProvider,
      Provider<QueryTicketDao> queryTicketDaoProvider) {
    this.queryServiceProvider = queryServiceProvider;
    this.queryTicketDaoProvider = queryTicketDaoProvider;
  }

  @Override
  public QueryRepositoryImpl get() {
    return newInstance(queryServiceProvider.get(), queryTicketDaoProvider.get());
  }

  public static QueryRepositoryImpl_Factory create(Provider<QueryService> queryServiceProvider,
      Provider<QueryTicketDao> queryTicketDaoProvider) {
    return new QueryRepositoryImpl_Factory(queryServiceProvider, queryTicketDaoProvider);
  }

  public static QueryRepositoryImpl newInstance(QueryService queryService,
      QueryTicketDao queryTicketDao) {
    return new QueryRepositoryImpl(queryService, queryTicketDao);
  }
}
