package com.example.myapplication.data.payment;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class MockPaymentService_Factory implements Factory<MockPaymentService> {
  @Override
  public MockPaymentService get() {
    return newInstance();
  }

  public static MockPaymentService_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MockPaymentService newInstance() {
    return new MockPaymentService();
  }

  private static final class InstanceHolder {
    private static final MockPaymentService_Factory INSTANCE = new MockPaymentService_Factory();
  }
}
