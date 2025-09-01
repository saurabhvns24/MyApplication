package com.example.myapplication.data.repository;

import com.example.myapplication.data.payment.MockPaymentService;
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
public final class PaymentRepositoryImpl_Factory implements Factory<PaymentRepositoryImpl> {
  private final Provider<MockPaymentService> mockPaymentServiceProvider;

  public PaymentRepositoryImpl_Factory(Provider<MockPaymentService> mockPaymentServiceProvider) {
    this.mockPaymentServiceProvider = mockPaymentServiceProvider;
  }

  @Override
  public PaymentRepositoryImpl get() {
    return newInstance(mockPaymentServiceProvider.get());
  }

  public static PaymentRepositoryImpl_Factory create(
      Provider<MockPaymentService> mockPaymentServiceProvider) {
    return new PaymentRepositoryImpl_Factory(mockPaymentServiceProvider);
  }

  public static PaymentRepositoryImpl newInstance(MockPaymentService mockPaymentService) {
    return new PaymentRepositoryImpl(mockPaymentService);
  }
}
