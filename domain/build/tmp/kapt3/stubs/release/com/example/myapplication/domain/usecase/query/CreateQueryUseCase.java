package com.example.myapplication.domain.usecase.query;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J`\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0015"}, d2 = {"Lcom/example/myapplication/domain/usecase/query/CreateQueryUseCase;", "", "queryRepository", "Lcom/example/myapplication/domain/repository/QueryRepository;", "(Lcom/example/myapplication/domain/repository/QueryRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/example/myapplication/domain/model/QueryTicket;", "Lcom/example/myapplication/domain/model/DomainResult;", "userId", "", "title", "description", "category", "Lcom/example/myapplication/domain/model/QueryCategory;", "priority", "Lcom/example/myapplication/domain/model/QueryPriority;", "photoUrls", "", "invoke-bMdYcbs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/myapplication/domain/model/QueryCategory;Lcom/example/myapplication/domain/model/QueryPriority;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_release"})
public final class CreateQueryUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.QueryRepository queryRepository = null;
    
    @javax.inject.Inject()
    public CreateQueryUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.QueryRepository queryRepository) {
        super();
    }
}