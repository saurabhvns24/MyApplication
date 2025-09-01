package com.example.myapplication.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ2\u0010\u000b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\fj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016JB\u0010\u0017\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u001dH\u0016J2\u0010\u001e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001f\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006 "}, d2 = {"Lcom/example/myapplication/data/repository/MetalPriceRepositoryImpl;", "Lcom/example/myapplication/domain/repository/MetalPriceRepository;", "metalPriceService", "Lcom/example/myapplication/data/remote/service/MetalPriceService;", "metalPriceDao", "Lcom/example/myapplication/data/local/dao/MetalPriceDao;", "metalPriceMapper", "Lcom/example/myapplication/data/mapper/MetalPriceMapper;", "metalPriceDataSource", "Lcom/example/myapplication/data/datasource/MetalPriceDataSource;", "(Lcom/example/myapplication/data/remote/service/MetalPriceService;Lcom/example/myapplication/data/local/dao/MetalPriceDao;Lcom/example/myapplication/data/mapper/MetalPriceMapper;Lcom/example/myapplication/data/datasource/MetalPriceDataSource;)V", "getLatestPrices", "Lkotlin/Result;", "", "Lcom/example/myapplication/domain/model/MetalPrice;", "Lcom/example/myapplication/domain/model/DomainResult;", "getLatestPrices-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetalPriceByType", "metalType", "Lcom/example/myapplication/domain/model/MetalType;", "getMetalPriceByType-gIAlu-s", "(Lcom/example/myapplication/domain/model/MetalType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetalPriceHistory", "days", "", "getMetalPriceHistory-0E7RQCE", "(Lcom/example/myapplication/domain/model/MetalType;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetalPrices", "Lkotlinx/coroutines/flow/Flow;", "refreshMetalPrices", "refreshMetalPrices-IoAF18A", "data_release"})
public final class MetalPriceRepositoryImpl implements com.example.myapplication.domain.repository.MetalPriceRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.remote.service.MetalPriceService metalPriceService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.local.dao.MetalPriceDao metalPriceDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.mapper.MetalPriceMapper metalPriceMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.datasource.MetalPriceDataSource metalPriceDataSource = null;
    
    @javax.inject.Inject()
    public MetalPriceRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.service.MetalPriceService metalPriceService, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.local.dao.MetalPriceDao metalPriceDao, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.mapper.MetalPriceMapper metalPriceMapper, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.datasource.MetalPriceDataSource metalPriceDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.MetalPrice>> getMetalPrices() {
        return null;
    }
}