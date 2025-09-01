package com.example.myapplication.data.di

import com.example.myapplication.data.mapper.UserMapper
import com.example.myapplication.data.mapper.MetalPriceMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MapperModule {
    
    @Provides
    @Singleton
    fun provideUserMapper(): UserMapper {
        return UserMapper
    }
    
    @Provides
    @Singleton
    fun provideMetalPriceMapper(): MetalPriceMapper {
        return MetalPriceMapper
    }
}
