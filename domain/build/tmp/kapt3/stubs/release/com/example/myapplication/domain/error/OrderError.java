package com.example.myapplication.domain.error;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "InsufficientStock", "InvalidAddress", "InvalidOrderData", "NetworkError", "OrderNotFound", "ServerError", "UnknownError", "Lcom/example/myapplication/domain/error/OrderError$InsufficientStock;", "Lcom/example/myapplication/domain/error/OrderError$InvalidAddress;", "Lcom/example/myapplication/domain/error/OrderError$InvalidOrderData;", "Lcom/example/myapplication/domain/error/OrderError$NetworkError;", "Lcom/example/myapplication/domain/error/OrderError$OrderNotFound;", "Lcom/example/myapplication/domain/error/OrderError$ServerError;", "Lcom/example/myapplication/domain/error/OrderError$UnknownError;", "domain_release"})
public abstract class OrderError extends java.lang.Exception {
    
    private OrderError() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$InsufficientStock;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class InsufficientStock extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.InsufficientStock INSTANCE = null;
        
        private InsufficientStock() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$InvalidAddress;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class InvalidAddress extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.InvalidAddress INSTANCE = null;
        
        private InvalidAddress() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$InvalidOrderData;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class InvalidOrderData extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.InvalidOrderData INSTANCE = null;
        
        private InvalidOrderData() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$NetworkError;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class NetworkError extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.NetworkError INSTANCE = null;
        
        private NetworkError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$OrderNotFound;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class OrderNotFound extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.OrderNotFound INSTANCE = null;
        
        private OrderNotFound() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$ServerError;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class ServerError extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.ServerError INSTANCE = null;
        
        private ServerError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/OrderError$UnknownError;", "Lcom/example/myapplication/domain/error/OrderError;", "()V", "domain_release"})
    public static final class UnknownError extends com.example.myapplication.domain.error.OrderError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.OrderError.UnknownError INSTANCE = null;
        
        private UnknownError() {
        }
    }
}