package com.example.myapplication.domain.usecase.order;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JT\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0018"}, d2 = {"Lcom/example/myapplication/domain/usecase/order/PlaceOrderUseCase;", "", "orderRepository", "Lcom/example/myapplication/domain/repository/OrderRepository;", "(Lcom/example/myapplication/domain/repository/OrderRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/Order;", "Lcom/example/myapplication/domain/model/DomainResult;", "userId", "", "items", "", "Lcom/example/myapplication/domain/model/OrderItem;", "shippingAddress", "Lcom/example/myapplication/domain/model/Address;", "billingAddress", "paymentMethod", "Lcom/example/myapplication/domain/model/PaymentMethod;", "invoke-hUnOzRk", "(Ljava/lang/String;Ljava/util/List;Lcom/example/myapplication/domain/model/Address;Lcom/example/myapplication/domain/model/Address;Lcom/example/myapplication/domain/model/PaymentMethod;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidAddress", "", "address", "domain_release"})
public final class PlaceOrderUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.OrderRepository orderRepository = null;
    
    @javax.inject.Inject()
    public PlaceOrderUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.OrderRepository orderRepository) {
        super();
    }
    
    private final boolean isValidAddress(com.example.myapplication.domain.model.Address address) {
        return false;
    }
}