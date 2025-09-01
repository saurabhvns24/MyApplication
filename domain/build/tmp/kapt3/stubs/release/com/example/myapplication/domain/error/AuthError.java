package com.example.myapplication.domain.error;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "EmailAlreadyExists", "InvalidCredentials", "InvalidEmail", "NetworkError", "ServerError", "UnknownError", "UserNotFound", "WeakPassword", "Lcom/example/myapplication/domain/error/AuthError$EmailAlreadyExists;", "Lcom/example/myapplication/domain/error/AuthError$InvalidCredentials;", "Lcom/example/myapplication/domain/error/AuthError$InvalidEmail;", "Lcom/example/myapplication/domain/error/AuthError$NetworkError;", "Lcom/example/myapplication/domain/error/AuthError$ServerError;", "Lcom/example/myapplication/domain/error/AuthError$UnknownError;", "Lcom/example/myapplication/domain/error/AuthError$UserNotFound;", "Lcom/example/myapplication/domain/error/AuthError$WeakPassword;", "domain_release"})
public abstract class AuthError extends java.lang.Exception {
    
    private AuthError() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$EmailAlreadyExists;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class EmailAlreadyExists extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.EmailAlreadyExists INSTANCE = null;
        
        private EmailAlreadyExists() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$InvalidCredentials;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class InvalidCredentials extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.InvalidCredentials INSTANCE = null;
        
        private InvalidCredentials() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$InvalidEmail;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class InvalidEmail extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.InvalidEmail INSTANCE = null;
        
        private InvalidEmail() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$NetworkError;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class NetworkError extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.NetworkError INSTANCE = null;
        
        private NetworkError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$ServerError;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class ServerError extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.ServerError INSTANCE = null;
        
        private ServerError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$UnknownError;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class UnknownError extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.UnknownError INSTANCE = null;
        
        private UnknownError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$UserNotFound;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class UserNotFound extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.UserNotFound INSTANCE = null;
        
        private UserNotFound() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/AuthError$WeakPassword;", "Lcom/example/myapplication/domain/error/AuthError;", "()V", "domain_release"})
    public static final class WeakPassword extends com.example.myapplication.domain.error.AuthError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.AuthError.WeakPassword INSTANCE = null;
        
        private WeakPassword() {
        }
    }
}