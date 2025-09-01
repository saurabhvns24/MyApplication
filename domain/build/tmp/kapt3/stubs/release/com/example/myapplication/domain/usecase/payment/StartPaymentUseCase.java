package com.example.myapplication.domain.usecase.payment;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JZ\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011H\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0016"}, d2 = {"Lcom/example/myapplication/domain/usecase/payment/StartPaymentUseCase;", "", "paymentRepository", "Lcom/example/myapplication/domain/repository/PaymentRepository;", "(Lcom/example/myapplication/domain/repository/PaymentRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/PaymentResult;", "Lcom/example/myapplication/domain/model/DomainResult;", "orderId", "", "amount", "", "currency", "paymentMethod", "Lcom/example/myapplication/domain/model/PaymentMethod;", "paymentDetails", "", "invoke-hUnOzRk", "(Ljava/lang/String;DLjava/lang/String;Lcom/example/myapplication/domain/model/PaymentMethod;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidPaymentDetails", "", "domain_release"})
public final class StartPaymentUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.PaymentRepository paymentRepository = null;
    
    @javax.inject.Inject()
    public StartPaymentUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.PaymentRepository paymentRepository) {
        super();
    }
    
    private final boolean isValidPaymentDetails(com.example.myapplication.domain.model.PaymentMethod paymentMethod, java.util.Map<java.lang.String, java.lang.String> paymentDetails) {
        return false;
    }
}