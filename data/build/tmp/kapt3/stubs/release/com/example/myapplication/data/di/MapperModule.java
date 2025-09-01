package com.example.myapplication.data.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2 = {"Lcom/example/myapplication/data/di/MapperModule;", "", "()V", "provideMetalPriceMapper", "Lcom/example/myapplication/data/mapper/MetalPriceMapper;", "provideUserMapper", "Lcom/example/myapplication/data/mapper/UserMapper;", "data_release"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class MapperModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.myapplication.data.di.MapperModule INSTANCE = null;
    
    private MapperModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.myapplication.data.mapper.UserMapper provideUserMapper() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.myapplication.data.mapper.MetalPriceMapper provideMetalPriceMapper() {
        return null;
    }
}