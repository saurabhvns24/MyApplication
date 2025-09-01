package com.example.myapplication.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\'J\u0018\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006\u0018"}, d2 = {"Lcom/example/myapplication/data/local/dao/MetalPriceDao;", "", "deleteAllPrices", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePricesByType", "metalType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMetalPrices", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/myapplication/data/local/entity/MetalPriceEntity;", "getLatestPriceByType", "getPriceHistoryByType", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMetalPrice", "metalPrice", "(Lcom/example/myapplication/data/local/entity/MetalPriceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMetalPrices", "metalPrices", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_release"})
@androidx.room.Dao()
public abstract interface MetalPriceDao {
    
    @androidx.room.Query(value = "SELECT * FROM metal_prices")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.myapplication.data.local.entity.MetalPriceEntity>> getAllMetalPrices();
    
    @androidx.room.Query(value = "SELECT * FROM metal_prices WHERE metalType = :metalType ORDER BY lastUpdated DESC LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLatestPriceByType(@org.jetbrains.annotations.NotNull()
    java.lang.String metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.myapplication.data.local.entity.MetalPriceEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM metal_prices WHERE metalType = :metalType ORDER BY lastUpdated DESC LIMIT :limit")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPriceHistoryByType(@org.jetbrains.annotations.NotNull()
    java.lang.String metalType, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.myapplication.data.local.entity.MetalPriceEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMetalPrice(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.local.entity.MetalPriceEntity metalPrice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMetalPrices(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.myapplication.data.local.entity.MetalPriceEntity> metalPrices, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM metal_prices WHERE metalType = :metalType")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deletePricesByType(@org.jetbrains.annotations.NotNull()
    java.lang.String metalType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM metal_prices")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAllPrices(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}