package com.example.myapplication.data.remote.service;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000e"}, d2 = {"Lcom/example/myapplication/data/remote/service/MetalPriceService;", "", "getMetalPriceByType", "Lcom/example/myapplication/data/remote/dto/MetalPriceResponseDto;", "metalType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetalPriceHistory", "days", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetalPrices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshMetalPrices", "data_release"})
public abstract interface MetalPriceService {
    
    @retrofit2.http.GET(value = "metal-prices")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMetalPrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.MetalPriceResponseDto> $completion);
    
    @retrofit2.http.GET(value = "metal-prices/{metalType}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMetalPriceByType(@retrofit2.http.Path(value = "metalType")
    @org.jetbrains.annotations.NotNull()
    java.lang.String metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.MetalPriceResponseDto> $completion);
    
    @retrofit2.http.GET(value = "metal-prices/{metalType}/history")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMetalPriceHistory(@retrofit2.http.Path(value = "metalType")
    @org.jetbrains.annotations.NotNull()
    java.lang.String metalType, @retrofit2.http.Query(value = "days")
    int days, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.MetalPriceResponseDto> $completion);
    
    @retrofit2.http.POST(value = "metal-prices/refresh")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshMetalPrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.MetalPriceResponseDto> $completion);
}