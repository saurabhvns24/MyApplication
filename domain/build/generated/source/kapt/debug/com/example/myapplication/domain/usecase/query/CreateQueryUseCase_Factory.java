package com.example.myapplication.domain.usecase.query;

import com.example.myapplication.domain.repository.QueryRepository;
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
public final class CreateQueryUseCase_Factory implements Factory<CreateQueryUseCase> {
  private final Provider<QueryRepository> queryRepositoryProvider;

  public CreateQueryUseCase_Factory(Provider<QueryRepository> queryRepositoryProvider) {
    this.queryRepositoryProvider = queryRepositoryProvider;
  }

  @Override
  public CreateQueryUseCase get() {
    return newInstance(queryRepositoryProvider.get());
  }

  public static CreateQueryUseCase_Factory create(
      Provider<QueryRepository> queryRepositoryProvider) {
    return new CreateQueryUseCase_Factory(queryRepositoryProvider);
  }

  public static CreateQueryUseCase newInstance(QueryRepository queryRepository) {
    return new CreateQueryUseCase(queryRepository);
  }
}
