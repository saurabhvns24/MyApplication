package com.example.myapplication.domain.usecase.textrecognition;

import com.example.myapplication.domain.repository.TextRecognitionRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class RecognizeTextUseCase_Factory implements Factory<RecognizeTextUseCase> {
  private final Provider<TextRecognitionRepository> textRecognitionRepositoryProvider;

  public RecognizeTextUseCase_Factory(
      Provider<TextRecognitionRepository> textRecognitionRepositoryProvider) {
    this.textRecognitionRepositoryProvider = textRecognitionRepositoryProvider;
  }

  @Override
  public RecognizeTextUseCase get() {
    return newInstance(textRecognitionRepositoryProvider.get());
  }

  public static RecognizeTextUseCase_Factory create(
      Provider<TextRecognitionRepository> textRecognitionRepositoryProvider) {
    return new RecognizeTextUseCase_Factory(textRecognitionRepositoryProvider);
  }

  public static RecognizeTextUseCase newInstance(
      TextRecognitionRepository textRecognitionRepository) {
    return new RecognizeTextUseCase(textRecognitionRepository);
  }
}
