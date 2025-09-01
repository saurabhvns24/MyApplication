package com.example.myapplication.data.remote.service;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0003\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0001\u0010\u0012\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u00a7@\u00a2\u0006\u0002\u0010\u0014J\"\u0010\u0015\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/example/myapplication/data/remote/service/OrderService;", "", "cancelOrder", "Lcom/example/myapplication/data/remote/dto/OrderDto;", "orderId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "request", "Lcom/example/myapplication/data/remote/dto/CreateOrderRequestDto;", "(Lcom/example/myapplication/data/remote/dto/CreateOrderRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrderById", "getOrderHistory", "", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrdersByStatus", "status", "getUserOrders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrder", "(Ljava/lang/String;Lcom/example/myapplication/data/remote/dto/CreateOrderRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public abstract interface OrderService {
    
    @retrofit2.http.GET(value = "orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.remote.dto.OrderDto>> $completion);
    
    @retrofit2.http.GET(value = "orders/{orderId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrderById(@retrofit2.http.Path(value = "orderId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.OrderDto> $completion);
    
    @retrofit2.http.POST(value = "orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createOrder(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.dto.CreateOrderRequestDto request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.OrderDto> $completion);
    
    @retrofit2.http.PUT(value = "orders/{orderId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateOrder(@retrofit2.http.Path(value = "orderId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String orderId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.dto.CreateOrderRequestDto request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.OrderDto> $completion);
    
    @retrofit2.http.DELETE(value = "orders/{orderId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelOrder(@retrofit2.http.Path(value = "orderId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String orderId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.OrderDto> $completion);
    
    @retrofit2.http.GET(value = "orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrdersByStatus(@retrofit2.http.Query(value = "status")
    @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.remote.dto.OrderDto>> $completion);
    
    @retrofit2.http.GET(value = "orders/history")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrderHistory(@retrofit2.http.Query(value = "limit")
    int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.remote.dto.OrderDto>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}