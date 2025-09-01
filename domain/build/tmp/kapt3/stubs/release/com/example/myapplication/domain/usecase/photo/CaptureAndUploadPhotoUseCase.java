package com.example.myapplication.domain.usecase.photo;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J6\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0086B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/domain/usecase/photo/CaptureAndUploadPhotoUseCase;", "", "queryRepository", "Lcom/example/myapplication/domain/repository/QueryRepository;", "(Lcom/example/myapplication/domain/repository/QueryRepository;)V", "invoke", "Lkotlin/Result;", "", "Lcom/example/myapplication/domain/model/DomainResult;", "imageBytes", "", "fileName", "invoke-0E7RQCE", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidImageFormat", "", "Companion", "domain_release"})
public final class CaptureAndUploadPhotoUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.QueryRepository queryRepository = null;
    private static final int MAX_FILE_SIZE = 10485760;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.myapplication.domain.usecase.photo.CaptureAndUploadPhotoUseCase.Companion Companion = null;
    
    @javax.inject.Inject()
    public CaptureAndUploadPhotoUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.QueryRepository queryRepository) {
        super();
    }
    
    private final boolean isValidImageFormat(java.lang.String fileName) {
        return false;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/example/myapplication/domain/usecase/photo/CaptureAndUploadPhotoUseCase$Companion;", "", "()V", "MAX_FILE_SIZE", "", "domain_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}