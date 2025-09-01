package com.example.myapplication.data.mlkit;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152\u0006\u0010\u001f\u001a\u00020 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152\u0006\u0010\"\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/example/myapplication/data/mlkit/TextRecognitionManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "textRecognizer", "Lcom/google/mlkit/vision/text/TextRecognizer;", "calculateConfidence", "", "visionText", "Lcom/google/mlkit/vision/text/Text;", "calculateElementConfidence", "element", "Lcom/google/mlkit/vision/text/Text$Element;", "close", "", "detectScriptType", "Lcom/example/myapplication/domain/model/ScriptType;", "text", "", "downloadModel", "Lkotlinx/coroutines/flow/Flow;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractBoundingBox", "Lcom/example/myapplication/domain/model/BoundingBox;", "isModelDownloaded", "processVisionText", "Lcom/example/myapplication/domain/model/TextRecognitionResult;", "recognizeText", "Lcom/example/myapplication/domain/model/RecognitionState;", "imageBytes", "", "recognizeTextFromUri", "imageUri", "data_release"})
public final class TextRecognitionManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.mlkit.vision.text.TextRecognizer textRecognizer = null;
    
    @javax.inject.Inject()
    public TextRecognitionManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeText(@org.jetbrains.annotations.NotNull()
    byte[] imageBytes) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.myapplication.domain.model.RecognitionState> recognizeTextFromUri(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUri) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.TextRecognitionResult processVisionText(com.google.mlkit.vision.text.Text visionText) {
        return null;
    }
    
    private final com.example.myapplication.domain.model.ScriptType detectScriptType(java.lang.String text) {
        return null;
    }
    
    private final float calculateConfidence(com.google.mlkit.vision.text.Text visionText) {
        return 0.0F;
    }
    
    private final float calculateElementConfidence(com.google.mlkit.vision.text.Text.Element element) {
        return 0.0F;
    }
    
    private final com.example.myapplication.domain.model.BoundingBox extractBoundingBox(com.google.mlkit.vision.text.Text visionText) {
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
    
    public final void close() {
    }
}