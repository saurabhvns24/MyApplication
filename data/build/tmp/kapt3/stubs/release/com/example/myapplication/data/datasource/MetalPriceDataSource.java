package com.example.myapplication.data.datasource;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0086@\u00a2\u0006\u0002\u0010\u0011R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/example/myapplication/data/datasource/MetalPriceDataSource;", "", "()V", "mockPrices", "", "Lcom/example/myapplication/domain/model/MetalType;", "", "fetchMetalPriceByType", "Lcom/example/myapplication/domain/model/MetalPrice;", "metalType", "(Lcom/example/myapplication/domain/model/MetalType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMetalPriceHistory", "", "days", "", "(Lcom/example/myapplication/domain/model/MetalType;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMetalPrices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public final class MetalPriceDataSource {
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.example.myapplication.domain.model.MetalType, java.lang.Double> mockPrices = null;
    
    @javax.inject.Inject()
    public MetalPriceDataSource() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchMetalPrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchMetalPriceByType(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.domain.model.MetalPrice> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchMetalPriceHistory(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, int days, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion) {
        return null;
    }
}