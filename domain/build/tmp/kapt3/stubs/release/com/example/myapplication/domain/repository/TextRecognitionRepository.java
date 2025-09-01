package com.example.myapplication.domain.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0004H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\f\u001a\u00020\rH&\u00a8\u0006\u000e"}, d2 = {"Lcom/example/myapplication/domain/repository/TextRecognitionRepository;", "", "downloadModel", "Lkotlinx/coroutines/flow/Flow;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isModelDownloaded", "recognizeText", "Lcom/example/myapplication/domain/model/RecognitionState;", "imageBytes", "", "recognizeTextFromUri", "imageUri", "", "domain_release"})
public abstract interface TextRecognitionRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeText(@org.jetbrains.annotations.NotNull()
    byte[] imageBytes);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeTextFromUri(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUri);
    
    public abstract boolean isModelDownloaded();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object downloadModel(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<java.lang.Boolean>> $completion);
}