package com.example.myapplication.domain.usecase.order;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0086\u0002J\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\nJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/example/myapplication/domain/usecase/order/FetchOrdersUseCase;", "", "orderRepository", "Lcom/example/myapplication/domain/repository/OrderRepository;", "(Lcom/example/myapplication/domain/repository/OrderRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/myapplication/domain/model/Order;", "userId", "", "invokeByStatus", "status", "invokeHistory", "limit", "", "domain_release"})
public final class FetchOrdersUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.OrderRepository orderRepository = null;
    
    @javax.inject.Inject()
    public FetchOrdersUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.OrderRepository orderRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> invokeByStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.Order>> invokeHistory(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, int limit) {
        return null;
    }
}