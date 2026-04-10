package com.snapprise.data.di;

import com.snapprise.data.db.dao.SessionDao;
import com.snapprise.domain.repository.SessionRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DataModule_ProvideSessionRepositoryFactory implements Factory<SessionRepository> {
  private final Provider<SessionDao> sessionDaoProvider;

  public DataModule_ProvideSessionRepositoryFactory(Provider<SessionDao> sessionDaoProvider) {
    this.sessionDaoProvider = sessionDaoProvider;
  }

  @Override
  public SessionRepository get() {
    return provideSessionRepository(sessionDaoProvider.get());
  }

  public static DataModule_ProvideSessionRepositoryFactory create(
      Provider<SessionDao> sessionDaoProvider) {
    return new DataModule_ProvideSessionRepositoryFactory(sessionDaoProvider);
  }

  public static SessionRepository provideSessionRepository(SessionDao sessionDao) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideSessionRepository(sessionDao));
  }
}
