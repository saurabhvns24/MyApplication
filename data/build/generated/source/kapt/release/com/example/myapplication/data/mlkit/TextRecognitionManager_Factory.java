package com.example.myapplication.data.mlkit;

import android.content.Context;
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
public final class TextRecognitionManager_Factory implements Factory<TextRecognitionManager> {
  private final Provider<Context> contextProvider;

  public TextRecognitionManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public TextRecognitionManager get() {
    return newInstance(contextProvider.get());
  }

  public static TextRecognitionManager_Factory create(Provider<Context> contextProvider) {
    return new TextRecognitionManager_Factory(contextProvider);
  }

  public static TextRecognitionManager newInstance(Context context) {
    return new TextRecognitionManager(context);
  }
}
