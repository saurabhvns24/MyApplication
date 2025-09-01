package com.example.myapplication.domain.usecase.payment;

import com.example.myapplication.domain.repository.PaymentRepository;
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
public final class StartPaymentUseCase_Factory implements Factory<StartPaymentUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public StartPaymentUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public StartPaymentUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static StartPaymentUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new StartPaymentUseCase_Factory(paymentRepositoryProvider);
  }

  public static StartPaymentUseCase newInstance(PaymentRepository paymentRepository) {
    return new StartPaymentUseCase(paymentRepository);
  }
}
