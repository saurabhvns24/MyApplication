package com.example.myapplication.data.remote.service;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0001\u0010\u000e\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u00a7@\u00a2\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/example/myapplication/data/remote/service/QueryService;", "", "createQuery", "Lcom/example/myapplication/data/remote/dto/QueryTicketDto;", "request", "Lcom/example/myapplication/data/remote/dto/CreateQueryRequestDto;", "(Lcom/example/myapplication/data/remote/dto/CreateQueryRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteQuery", "", "queryId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueriesByStatus", "", "status", "getQueryById", "getUserQueries", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateQuery", "(Ljava/lang/String;Lcom/example/myapplication/data/remote/dto/CreateQueryRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadPhoto", "Lcom/example/myapplication/data/remote/dto/PhotoUploadResponseDto;", "photo", "Lokhttp3/MultipartBody$Part;", "(Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
public abstract interface QueryService {
    
    @retrofit2.http.GET(value = "queries")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserQueries(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.remote.dto.QueryTicketDto>> $completion);
    
    @retrofit2.http.GET(value = "queries/{queryId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getQueryById(@retrofit2.http.Path(value = "queryId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String queryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.QueryTicketDto> $completion);
    
    @retrofit2.http.POST(value = "queries")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createQuery(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.dto.CreateQueryRequestDto request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.QueryTicketDto> $completion);
    
    @retrofit2.http.PUT(value = "queries/{queryId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateQuery(@retrofit2.http.Path(value = "queryId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String queryId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.remote.dto.CreateQueryRequestDto request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.QueryTicketDto> $completion);
    
    @retrofit2.http.DELETE(value = "queries/{queryId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteQuery(@retrofit2.http.Path(value = "queryId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String queryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @retrofit2.http.GET(value = "queries")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getQueriesByStatus(@retrofit2.http.Query(value = "status")
    @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.remote.dto.QueryTicketDto>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "queries/upload-photo")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadPhoto(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part photo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.remote.dto.PhotoUploadResponseDto> $completion);
}