package com.example.myapplication.domain.error;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\u0004\u0005\u0006\u0007\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r\u00a8\u0006\u000e"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "InvalidMetalType", "NetworkError", "PriceNotFound", "ServerError", "UnknownError", "Lcom/example/myapplication/domain/error/MetalPriceError$InvalidMetalType;", "Lcom/example/myapplication/domain/error/MetalPriceError$NetworkError;", "Lcom/example/myapplication/domain/error/MetalPriceError$PriceNotFound;", "Lcom/example/myapplication/domain/error/MetalPriceError$ServerError;", "Lcom/example/myapplication/domain/error/MetalPriceError$UnknownError;", "domain_release"})
public abstract class MetalPriceError extends java.lang.Exception {
    
    private MetalPriceError() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError$InvalidMetalType;", "Lcom/example/myapplication/domain/error/MetalPriceError;", "()V", "domain_release"})
    public static final class InvalidMetalType extends com.example.myapplication.domain.error.MetalPriceError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.MetalPriceError.InvalidMetalType INSTANCE = null;
        
        private InvalidMetalType() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError$NetworkError;", "Lcom/example/myapplication/domain/error/MetalPriceError;", "()V", "domain_release"})
    public static final class NetworkError extends com.example.myapplication.domain.error.MetalPriceError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.MetalPriceError.NetworkError INSTANCE = null;
        
        private NetworkError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError$PriceNotFound;", "Lcom/example/myapplication/domain/error/MetalPriceError;", "()V", "domain_release"})
    public static final class PriceNotFound extends com.example.myapplication.domain.error.MetalPriceError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.MetalPriceError.PriceNotFound INSTANCE = null;
        
        private PriceNotFound() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError$ServerError;", "Lcom/example/myapplication/domain/error/MetalPriceError;", "()V", "domain_release"})
    public static final class ServerError extends com.example.myapplication.domain.error.MetalPriceError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.MetalPriceError.ServerError INSTANCE = null;
        
        private ServerError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/MetalPriceError$UnknownError;", "Lcom/example/myapplication/domain/error/MetalPriceError;", "()V", "domain_release"})
    public static final class UnknownError extends com.example.myapplication.domain.error.MetalPriceError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.MetalPriceError.UnknownError INSTANCE = null;
        
        private UnknownError() {
        }
    }
}