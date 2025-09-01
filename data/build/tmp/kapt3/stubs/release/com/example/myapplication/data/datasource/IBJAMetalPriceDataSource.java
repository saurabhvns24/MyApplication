package com.example.myapplication.data.datasource;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/example/myapplication/data/datasource/IBJAMetalPriceDataSource;", "Lcom/example/myapplication/data/datasource/IBJAMetalPriceService;", "()V", "fetchHistoricalPrices", "", "Lcom/example/myapplication/domain/model/MetalPrice;", "metalType", "Lcom/example/myapplication/domain/model/MetalType;", "days", "", "(Lcom/example/myapplication/domain/model/MetalType;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLivePrices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPriceByType", "(Lcom/example/myapplication/domain/model/MetalType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public final class IBJAMetalPriceDataSource implements com.example.myapplication.data.datasource.IBJAMetalPriceService {
    
    @javax.inject.Inject()
    public IBJAMetalPriceDataSource() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object fetchLivePrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object fetchHistoricalPrices(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, int days, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object fetchPriceByType(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.domain.model.MetalPrice> $completion) {
        return null;
    }
}