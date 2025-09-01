package com.example.myapplication.domain.error;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "InsufficientFunds", "InvalidCard", "InvalidPaymentData", "NetworkError", "PaymentFailed", "ServerError", "UnknownError", "Lcom/example/myapplication/domain/error/PaymentError$InsufficientFunds;", "Lcom/example/myapplication/domain/error/PaymentError$InvalidCard;", "Lcom/example/myapplication/domain/error/PaymentError$InvalidPaymentData;", "Lcom/example/myapplication/domain/error/PaymentError$NetworkError;", "Lcom/example/myapplication/domain/error/PaymentError$PaymentFailed;", "Lcom/example/myapplication/domain/error/PaymentError$ServerError;", "Lcom/example/myapplication/domain/error/PaymentError$UnknownError;", "domain_release"})
public abstract class PaymentError extends java.lang.Exception {
    
    private PaymentError() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$InsufficientFunds;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class InsufficientFunds extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.InsufficientFunds INSTANCE = null;
        
        private InsufficientFunds() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$InvalidCard;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class InvalidCard extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.InvalidCard INSTANCE = null;
        
        private InvalidCard() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$InvalidPaymentData;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class InvalidPaymentData extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.InvalidPaymentData INSTANCE = null;
        
        private InvalidPaymentData() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$NetworkError;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class NetworkError extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.NetworkError INSTANCE = null;
        
        private NetworkError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$PaymentFailed;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class PaymentFailed extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.PaymentFailed INSTANCE = null;
        
        private PaymentFailed() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$ServerError;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class ServerError extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.ServerError INSTANCE = null;
        
        private ServerError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PaymentError$UnknownError;", "Lcom/example/myapplication/domain/error/PaymentError;", "()V", "domain_release"})
    public static final class UnknownError extends com.example.myapplication.domain.error.PaymentError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PaymentError.UnknownError INSTANCE = null;
        
        private UnknownError() {
        }
    }
}