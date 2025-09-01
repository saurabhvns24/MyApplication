package com.example.myapplication.domain.error;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0006\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "FileTooLarge", "InvalidImage", "NetworkError", "ServerError", "UnknownError", "UploadFailed", "Lcom/example/myapplication/domain/error/PhotoUploadError$FileTooLarge;", "Lcom/example/myapplication/domain/error/PhotoUploadError$InvalidImage;", "Lcom/example/myapplication/domain/error/PhotoUploadError$NetworkError;", "Lcom/example/myapplication/domain/error/PhotoUploadError$ServerError;", "Lcom/example/myapplication/domain/error/PhotoUploadError$UnknownError;", "Lcom/example/myapplication/domain/error/PhotoUploadError$UploadFailed;", "domain_release"})
public abstract class PhotoUploadError extends java.lang.Exception {
    
    private PhotoUploadError() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$FileTooLarge;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class FileTooLarge extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.FileTooLarge INSTANCE = null;
        
        private FileTooLarge() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$InvalidImage;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class InvalidImage extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.InvalidImage INSTANCE = null;
        
        private InvalidImage() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$NetworkError;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class NetworkError extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.NetworkError INSTANCE = null;
        
        private NetworkError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$ServerError;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class ServerError extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.ServerError INSTANCE = null;
        
        private ServerError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$UnknownError;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class UnknownError extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.UnknownError INSTANCE = null;
        
        private UnknownError() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/myapplication/domain/error/PhotoUploadError$UploadFailed;", "Lcom/example/myapplication/domain/error/PhotoUploadError;", "()V", "domain_release"})
    public static final class UploadFailed extends com.example.myapplication.domain.error.PhotoUploadError {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.myapplication.domain.error.PhotoUploadError.UploadFailed INSTANCE = null;
        
        private UploadFailed() {
        }
    }
}