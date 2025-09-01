package com.example.myapplication.data.repository;

import com.example.myapplication.data.local.dao.OrderDao;
import com.example.myapplication.data.remote.service.OrderService;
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
public final class OrderRepositoryImpl_Factory implements Factory<OrderRepositoryImpl> {
  private final Provider<OrderService> orderServiceProvider;

  private final Provider<OrderDao> orderDaoProvider;

  public OrderRepositoryImpl_Factory(Provider<OrderService> orderServiceProvider,
      Provider<OrderDao> orderDaoProvider) {
    this.orderServiceProvider = orderServiceProvider;
    this.orderDaoProvider = orderDaoProvider;
  }

  @Override
  public OrderRepositoryImpl get() {
    return newInstance(orderServiceProvider.get(), orderDaoProvider.get());
  }

  public static OrderRepositoryImpl_Factory create(Provider<OrderService> orderServiceProvider,
      Provider<OrderDao> orderDaoProvider) {
    return new OrderRepositoryImpl_Factory(orderServiceProvider, orderDaoProvider);
  }

  public static OrderRepositoryImpl newInstance(OrderService orderService, OrderDao orderDao) {
    return new OrderRepositoryImpl(orderService, orderDao);
  }
}
