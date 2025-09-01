package com.example.myapplication.data.repository;

import com.example.myapplication.data.mlkit.TextRecognitionManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class TextRecognitionRepositoryImpl_Factory implements Factory<TextRecognitionRepositoryImpl> {
  private final Provider<TextRecognitionManager> textRecognitionManagerProvider;

  public TextRecognitionRepositoryImpl_Factory(
      Provider<TextRecognitionManager> textRecognitionManagerProvider) {
    this.textRecognitionManagerProvider = textRecognitionManagerProvider;
  }

  @Override
  public TextRecognitionRepositoryImpl get() {
    return newInstance(textRecognitionManagerProvider.get());
  }

  public static TextRecognitionRepositoryImpl_Factory create(
      Provider<TextRecognitionManager> textRecognitionManagerProvider) {
    return new TextRecognitionRepositoryImpl_Factory(textRecognitionManagerProvider);
  }

  public static TextRecognitionRepositoryImpl newInstance(
      TextRecognitionManager textRecognitionManager) {
    return new TextRecognitionRepositoryImpl(textRecognitionManager);
  }
}
