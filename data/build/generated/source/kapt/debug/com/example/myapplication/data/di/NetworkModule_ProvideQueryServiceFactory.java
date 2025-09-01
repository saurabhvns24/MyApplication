package com.example.myapplication.data.di;

import com.example.myapplication.data.remote.service.QueryService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideQueryServiceFactory implements Factory<QueryService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideQueryServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public QueryService get() {
    return provideQueryService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideQueryServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideQueryServiceFactory(retrofitProvider);
  }

  public static QueryService provideQueryService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideQueryService(retrofit));
  }
}
