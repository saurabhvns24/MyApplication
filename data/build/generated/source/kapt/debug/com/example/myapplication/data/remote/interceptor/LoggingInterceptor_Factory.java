package com.example.myapplication.data.remote.interceptor;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class LoggingInterceptor_Factory implements Factory<LoggingInterceptor> {
  @Override
  public LoggingInterceptor get() {
    return newInstance();
  }

  public static LoggingInterceptor_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static LoggingInterceptor newInstance() {
    return new LoggingInterceptor();
  }

  private static final class InstanceHolder {
    private static final LoggingInterceptor_Factory INSTANCE = new LoggingInterceptor_Factory();
  }
}
