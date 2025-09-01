package com.example.myapplication.domain.usecase.metalprice;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0086\u0002J.\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\nj\b\u0012\u0004\u0012\u00020\b`\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJB\u0010\u0010\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\u000bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0016\u0010\u0017J2\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\u000bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001a"}, d2 = {"Lcom/example/myapplication/domain/usecase/metalprice/FetchMetalPricesUseCase;", "", "metalPriceRepository", "Lcom/example/myapplication/domain/repository/MetalPriceRepository;", "(Lcom/example/myapplication/domain/repository/MetalPriceRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/myapplication/domain/model/MetalPrice;", "invokeByType", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/DomainResult;", "metalType", "Lcom/example/myapplication/domain/model/MetalType;", "invokeByType-gIAlu-s", "(Lcom/example/myapplication/domain/model/MetalType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeHistory", "days", "", "invokeHistory-0E7RQCE", "(Lcom/example/myapplication/domain/model/MetalType;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeLatest", "invokeLatest-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeRefresh", "invokeRefresh-IoAF18A", "domain_release"})
public final class FetchMetalPricesUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.MetalPriceRepository metalPriceRepository = null;
    
    @javax.inject.Inject()
    public FetchMetalPricesUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.MetalPriceRepository metalPriceRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.MetalPrice>> invoke() {
        return null;
    }
}