package com.example.myapplication.data.di

import com.example.myapplication.data.repository.*
import com.example.myapplication.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    
    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository
    
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
    
    @Binds
    @Singleton
    abstract fun bindMetalPriceRepository(
        metalPriceRepositoryImpl: MetalPriceRepositoryImpl
    ): MetalPriceRepository
    
    @Binds
    @Singleton
    abstract fun bindPaymentRepository(
        paymentRepositoryImpl: PaymentRepositoryImpl
    ): PaymentRepository
    
    @Binds
    @Singleton
    abstract fun bindQueryRepository(
        queryRepositoryImpl: QueryRepositoryImpl
    ): QueryRepository
    
    @Binds
    @Singleton
    abstract fun bindOrderRepository(
        orderRepositoryImpl: OrderRepositoryImpl
    ): OrderRepository
    
    @Binds
    @Singleton
    abstract fun bindTextRecognitionRepository(
        textRecognitionRepositoryImpl: TextRecognitionRepositoryImpl
    ): TextRecognitionRepository
}
