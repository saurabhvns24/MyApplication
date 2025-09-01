package com.example.myapplication.domain.usecase.textrecognition;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/domain/usecase/textrecognition/RecognizeTextUseCase;", "", "textRecognitionRepository", "Lcom/example/myapplication/domain/repository/TextRecognitionRepository;", "(Lcom/example/myapplication/domain/repository/TextRecognitionRepository;)V", "downloadModel", "Lkotlinx/coroutines/flow/Flow;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "Lcom/example/myapplication/domain/model/RecognitionState;", "imageBytes", "", "invokeFromUri", "imageUri", "", "isModelDownloaded", "domain_release"})
public final class RecognizeTextUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.domain.repository.TextRecognitionRepository textRecognitionRepository = null;
    
    @javax.inject.Inject()
    public RecognizeTextUseCase(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.domain.repository.TextRecognitionRepository textRecognitionRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> invoke(@org.jetbrains.annotations.NotNull()
    byte[] imageBytes) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> invokeFromUri(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUri) {
        return null;
    }
    
    public final boolean isModelDownloaded() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object downloadModel(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<java.lang.Boolean>> $completion) {
        return null;
    }
}