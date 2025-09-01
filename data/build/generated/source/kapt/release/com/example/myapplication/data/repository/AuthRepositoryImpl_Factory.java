package com.example.myapplication.data.repository;

import com.example.myapplication.data.local.dao.UserDao;
import com.example.myapplication.data.mapper.UserMapper;
import com.example.myapplication.data.remote.service.AuthService;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<AuthService> authServiceProvider;

  private final Provider<UserDao> userDaoProvider;

  private final Provider<UserMapper> userMapperProvider;

  public AuthRepositoryImpl_Factory(Provider<AuthService> authServiceProvider,
      Provider<UserDao> userDaoProvider, Provider<UserMapper> userMapperProvider) {
    this.authServiceProvider = authServiceProvider;
    this.userDaoProvider = userDaoProvider;
    this.userMapperProvider = userMapperProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(authServiceProvider.get(), userDaoProvider.get(), userMapperProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<AuthService> authServiceProvider,
      Provider<UserDao> userDaoProvider, Provider<UserMapper> userMapperProvider) {
    return new AuthRepositoryImpl_Factory(authServiceProvider, userDaoProvider, userMapperProvider);
  }

  public static AuthRepositoryImpl newInstance(AuthService authService, UserDao userDao,
      UserMapper userMapper) {
    return new AuthRepositoryImpl(authService, userDao, userMapper);
  }
}
