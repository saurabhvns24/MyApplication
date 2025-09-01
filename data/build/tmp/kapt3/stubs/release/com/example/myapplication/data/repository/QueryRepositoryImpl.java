package com.example.myapplication.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u000b\u001a\u00020\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\bj\b\u0012\u0004\u0012\u00020\u000f`\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0013J.\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u0013J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010#\u001a\u00020\u0011H\u0002J.\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u000b\u001a\u00020\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b%\u0010\rJ6\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00110\bj\b\u0012\u0004\u0012\u00020\u0011`\n2\u0006\u0010\'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b*\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006,"}, d2 = {"Lcom/example/myapplication/data/repository/QueryRepositoryImpl;", "Lcom/example/myapplication/domain/repository/QueryRepository;", "queryService", "Lcom/example/myapplication/data/remote/service/QueryService;", "queryTicketDao", "Lcom/example/myapplication/data/local/dao/QueryTicketDao;", "(Lcom/example/myapplication/data/remote/service/QueryService;Lcom/example/myapplication/data/local/dao/QueryTicketDao;)V", "createQuery", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/QueryTicket;", "Lcom/example/myapplication/domain/model/DomainResult;", "query", "createQuery-gIAlu-s", "(Lcom/example/myapplication/domain/model/QueryTicket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteQuery", "", "queryId", "", "deleteQuery-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueriesByStatus", "Lkotlinx/coroutines/flow/Flow;", "", "status", "getQueryById", "getQueryById-gIAlu-s", "getUserQueries", "userId", "mapDomainToEntity", "Lcom/example/myapplication/data/local/entity/QueryTicketEntity;", "domain", "mapDtoToDomain", "dto", "Lcom/example/myapplication/data/remote/dto/QueryTicketDto;", "parsePhotoUrls", "photoUrlsString", "updateQuery", "updateQuery-gIAlu-s", "uploadPhoto", "imageBytes", "", "fileName", "uploadPhoto-0E7RQCE", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public final class QueryRepositoryImpl implements com.example.myapplication.domain.repository.QueryRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.remote.service.QueryService queryService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.local.dao.QueryTicketDao queryTicketDao = null;
    
    @javax.inject.Inject()
    public QueryRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.service.QueryService queryService, @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.local.dao.QueryTicketDao queryTicketDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.domain.model.QueryTicket>> getUserQueries(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getQueriesByStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends java.util.List<com.example.myapplication.domain.model.QueryTicket>>> $completion) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.QueryTicket mapDtoToDomain(com.example.myapplication.data.remote.dto.QueryTicketDto dto) {
        return null;
    }
    
    private final com.example.myapplication.data.local.entity.QueryTicketEntity mapDomainToEntity(com.example.myapplication.domain.model.QueryTicket domain) {
        return null;
    }
    
    private final java.util.List<java.lang.String> parsePhotoUrls(java.lang.String photoUrlsString) {
        return null;
    }
}