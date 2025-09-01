package com.example.myapplication.domain.usecase.payment;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J6\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/domain/usecase/payment/VerifyPaymentUseCase;", "", "paymentRepository", "Lcom/example/myapplication/domain/repository/PaymentRepository;", "(Lcom/example/myapplication/domain/repository/PaymentRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/PaymentResult;", "Lcom/example/myapplication/domain/model/DomainResult;", "paymentId", "", "verificationToken", "invoke-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeStatus", "invokeStatus-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_release"})
public final class VerifyPaymentUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.PaymentRepository paymentRepository = null;
    
    @javax.inject.Inject()
    public VerifyPaymentUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.PaymentRepository paymentRepository) {
        super();
    }
}