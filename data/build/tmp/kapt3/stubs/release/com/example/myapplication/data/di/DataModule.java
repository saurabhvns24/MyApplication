package com.example.myapplication.data.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\'J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\'\u00a8\u0006\u001f"}, d2 = {"Lcom/example/myapplication/data/di/DataModule;", "", "()V", "bindAuthRepository", "Lcom/example/myapplication/domain/repository/AuthRepository;", "authRepositoryImpl", "Lcom/example/myapplication/data/repository/AuthRepositoryImpl;", "bindMetalPriceRepository", "Lcom/example/myapplication/domain/repository/MetalPriceRepository;", "metalPriceRepositoryImpl", "Lcom/example/myapplication/data/repository/MetalPriceRepositoryImpl;", "bindOrderRepository", "Lcom/example/myapplication/domain/repository/OrderRepository;", "orderRepositoryImpl", "Lcom/example/myapplication/data/repository/OrderRepositoryImpl;", "bindPaymentRepository", "Lcom/example/myapplication/domain/repository/PaymentRepository;", "paymentRepositoryImpl", "Lcom/example/myapplication/data/repository/PaymentRepositoryImpl;", "bindQueryRepository", "Lcom/example/myapplication/domain/repository/QueryRepository;", "queryRepositoryImpl", "Lcom/example/myapplication/data/repository/QueryRepositoryImpl;", "bindTextRecognitionRepository", "Lcom/example/myapplication/domain/repository/TextRecognitionRepository;", "textRecognitionRepositoryImpl", "Lcom/example/myapplication/data/repository/TextRecognitionRepositoryImpl;", "bindUserRepository", "Lcom/example/myapplication/domain/repository/UserRepository;", "userRepositoryImpl", "Lcom/example/myapplication/data/repository/UserRepositoryImpl;", "data_release"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class DataModule {
    
    public DataModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.UserRepository bindUserRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.UserRepositoryImpl userRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.AuthRepositoryImpl authRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.MetalPriceRepository bindMetalPriceRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.MetalPriceRepositoryImpl metalPriceRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.PaymentRepository bindPaymentRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.PaymentRepositoryImpl paymentRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.QueryRepository bindQueryRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.QueryRepositoryImpl queryRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.OrderRepository bindOrderRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.OrderRepositoryImpl orderRepositoryImpl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.myapplication.domain.repository.TextRecognitionRepository bindTextRecognitionRepository(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.repository.TextRecognitionRepositoryImpl textRecognitionRepositoryImpl);
}