package com.example.myapplication.data.datasource;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/example/myapplication/data/datasource/IBJAMetalPriceService;", "", "fetchHistoricalPrices", "", "Lcom/example/myapplication/domain/model/MetalPrice;", "metalType", "Lcom/example/myapplication/domain/model/MetalType;", "days", "", "(Lcom/example/myapplication/domain/model/MetalType;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLivePrices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPriceByType", "(Lcom/example/myapplication/domain/model/MetalType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public abstract interface IBJAMetalPriceService {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object fetchLivePrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object fetchHistoricalPrices(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, int days, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.domain.model.MetalPrice>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object fetchPriceByType(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.model.MetalType metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.domain.model.MetalPrice> $completion);
}