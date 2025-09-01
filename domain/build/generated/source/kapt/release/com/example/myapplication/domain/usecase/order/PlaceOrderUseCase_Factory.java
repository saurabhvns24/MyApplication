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
public final class PlaceOrderUseCase_Factory implements Factory<PlaceOrderUseCase> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  public PlaceOrderUseCase_Factory(Provider<OrderRepository> orderRepositoryProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
  }

  @Override
  public PlaceOrderUseCase get() {
    return newInstance(orderRepositoryProvider.get());
  }

  public static PlaceOrderUseCase_Factory create(
      Provider<OrderRepository> orderRepositoryProvider) {
    return new PlaceOrderUseCase_Factory(orderRepositoryProvider);
  }

  public static PlaceOrderUseCase newInstance(OrderRepository orderRepository) {
    return new PlaceOrderUseCase(orderRepository);
  }
}
