package com.example.myapplication.domain.usecase.order;

import com.example.myapplication.domain.repository.OrderRepository;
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
public final class FetchOrdersUseCase_Factory implements Factory<FetchOrdersUseCase> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  public FetchOrdersUseCase_Factory(Provider<OrderRepository> orderRepositoryProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
  }

  @Override
  public FetchOrdersUseCase get() {
    return newInstance(orderRepositoryProvider.get());
  }

  public static FetchOrdersUseCase_Factory create(
      Provider<OrderRepository> orderRepositoryProvider) {
    return new FetchOrdersUseCase_Factory(orderRepositoryProvider);
  }

  public static FetchOrdersUseCase newInstance(OrderRepository orderRepository) {
    return new FetchOrdersUseCase(orderRepository);
  }
}
