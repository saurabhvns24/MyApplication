package com.example.myapplication.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/data/repository/TextRecognitionRepositoryImpl;", "Lcom/example/myapplication/domain/repository/TextRecognitionRepository;", "textRecognitionManager", "Lcom/example/myapplication/data/mlkit/TextRecognitionManager;", "(Lcom/example/myapplication/data/mlkit/TextRecognitionManager;)V", "downloadModel", "Lkotlinx/coroutines/flow/Flow;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isModelDownloaded", "recognizeText", "Lcom/example/myapplication/domain/model/RecognitionState;", "imageBytes", "", "recognizeTextFromUri", "imageUri", "", "data_release"})
public final class TextRecognitionRepositoryImpl implements com.example.myapplication.domain.repository.TextRecognitionRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.myapplication.data.mlkit.TextRecognitionManager textRecognitionManager = null;
    
    @javax.inject.Inject()
    public TextRecognitionRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.myapplication.data.mlkit.TextRecognitionManager textRecognitionManager) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeText(@org.jetbrains.annotations.NotNull()
    byte[] imageBytes) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeTextFromUri(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUri) {
        return null;
    }
    
    @java.lang.Override()
    public boolean isModelDownloaded() {
        return false;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object downloadModel(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<java.lang.Boolean>> $completion) {
        return null;
    }
}