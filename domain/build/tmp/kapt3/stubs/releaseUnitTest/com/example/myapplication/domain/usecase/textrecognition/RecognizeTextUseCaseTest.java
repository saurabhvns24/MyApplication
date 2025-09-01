package com.example.myapplication.domain.usecase.textrecognition;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0007J\b\u0010\n\u001a\u00020\bH\u0007J\f\u0010\u000b\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\f\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\r\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\u000e\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\u000f\u001a\u00060\bj\u0002`\tH\u0007J\b\u0010\u0010\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/example/myapplication/domain/usecase/textrecognition/RecognizeTextUseCaseTest;", "", "()V", "recognizeTextUseCase", "Lcom/example/myapplication/domain/usecase/textrecognition/RecognizeTextUseCase;", "textRecognitionRepository", "Lcom/example/myapplication/domain/repository/TextRecognitionRepository;", "downloadModel returns success flow", "", "Lkotlinx/coroutines/test/TestResult;", "isModelDownloaded returns true when model is available", "recognizeText handles Urdu script correctly", "recognizeText handles unknown script gracefully", "recognizeText returns error state on failure", "recognizeText returns processing state then success", "recognizeTextFromUri returns success for valid URI", "setUp", "domain_releaseUnitTest"})
public final class RecognizeTextUseCaseTest {
    private com.example.myapplication.domain.repository.TextRecognitionRepository textRecognitionRepository;
    private com.example.myapplication.domain.usecase.textrecognition.RecognizeTextUseCase recognizeTextUseCase;
    
    public RecognizeTextUseCaseTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
}