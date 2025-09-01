package com.example.myapplication.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J.\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0014\u001a\u00020\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u000eJ$\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b0\u001a2\u0006\u0010 \u001a\u00020\fH\u0016J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\fH\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0010H\u0002J\u0010\u0010\'\u001a\u00020(2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010#\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020-2\u0006\u0010&\u001a\u00020,H\u0002J.\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0014\u001a\u00020\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b0\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00061"}, d2 = {"Lcom/example/myapplication/data/repository/OrderRepositoryImpl;", "Lcom/example/myapplication/domain/repository/OrderRepository;", "orderService", "Lcom/example/myapplication/data/remote/service/OrderService;", "orderDao", "Lcom/example/myapplication/data/local/dao/OrderDao;", "(Lcom/example/myapplication/data/remote/service/OrderService;Lcom/example/myapplication/data/local/dao/OrderDao;)V", "cancelOrder", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/Order;", "Lcom/example/myapplication/domain/model/DomainResult;", "orderId", "", "cancelOrder-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createEmptyAddress", "Lcom/example/myapplication/domain/model/Address;", "type", "Lcom/example/myapplication/domain/model/AddressType;", "createOrder", "order", "createOrder-gIAlu-s", "(Lcom/example/myapplication/domain/model/Order;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrderById", "getOrderById-gIAlu-s", "getOrderHistory", "Lkotlinx/coroutines/flow/Flow;", "", "userId", "limit", "", "getOrdersByStatus", "status", "getUserOrders", "mapAddressDtoToDomain", "dto", "Lcom/example/myapplication/data/remote/dto/AddressDto;", "mapAddressToDto", "domain", "mapDomainToEntity", "Lcom/example/myapplication/data/local/entity/OrderEntity;", "mapDtoToDomain", "Lcom/example/myapplication/data/remote/dto/OrderDto;", "mapOrderItemDtoToDomain", "Lcom/example/myapplication/domain/model/OrderItem;", "Lcom/example/myapplication/data/remote/dto/OrderItemDto;", "mapOrderItemToDto", "updateOrder", "updateOrder-gIAlu-s", "data_release"})
public final class OrderRepositoryImpl implements com.example.myapplication.domain.repository.OrderRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.remote.service.OrderService orderService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.local.dao.OrderDao orderDao = null;
    
    @javax.inject.Inject()
    public OrderRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.service.OrderService orderService, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.local.dao.OrderDao orderDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> getUserOrders(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> getOrdersByStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> getOrderHistory(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, int limit) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.Order mapDtoToDomain(com.example.myapplication.data.remote.dto.OrderDto dto) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.OrderItem mapOrderItemDtoToDomain(com.example.myapplication.data.remote.dto.OrderItemDto dto) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.Address mapAddressDtoToDomain(com.example.myapplication.data.remote.dto.AddressDto dto) {
        return null;
    }
    
    private final com.example.myapplication.data.remote.dto.OrderItemDto mapOrderItemToDto(com.example.myapplication.domain.model.OrderItem domain) {
        return null;
    }
    
    private final com.example.myapplication.data.remote.dto.AddressDto mapAddressToDto(com.example.myapplication.domain.model.Address domain) {
        return null;
    }
    
    private final com.example.myapplication.data.local.entity.OrderEntity mapDomainToEntity(com.example.myapplication.domain.model.Order domain) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.Address createEmptyAddress(com.example.myapplication.domain.model.AddressType type) {
        return null;
    }
}