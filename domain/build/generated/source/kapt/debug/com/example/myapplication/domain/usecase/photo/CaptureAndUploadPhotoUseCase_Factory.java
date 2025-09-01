package com.example.myapplication.domain.usecase.photo;

import com.example.myapplication.domain.repository.QueryRepository;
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
public final class CaptureAndUploadPhotoUseCase_Factory implements Factory<CaptureAndUploadPhotoUseCase> {
  private final Provider<QueryRepository> queryRepositoryProvider;

  public CaptureAndUploadPhotoUseCase_Factory(Provider<QueryRepository> queryRepositoryProvider) {
    this.queryRepositoryProvider = queryRepositoryProvider;
  }

  @Override
  public CaptureAndUploadPhotoUseCase get() {
    return newInstance(queryRepositoryProvider.get());
  }

  public static CaptureAndUploadPhotoUseCase_Factory create(
      Provider<QueryRepository> queryRepositoryProvider) {
    return new CaptureAndUploadPhotoUseCase_Factory(queryRepositoryProvider);
  }

  public static CaptureAndUploadPhotoUseCase newInstance(QueryRepository queryRepository) {
    return new CaptureAndUploadPhotoUseCase(queryRepository);
  }
}
