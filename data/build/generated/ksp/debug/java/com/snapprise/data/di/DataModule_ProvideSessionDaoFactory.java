package com.snapprise.data.di;

import com.snapprise.data.db.SnappriseDatabase;
import com.snapprise.data.db.dao.SessionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DataModule_ProvideSessionDaoFactory implements Factory<SessionDao> {
  private final Provider<SnappriseDatabase> databaseProvider;

  public DataModule_ProvideSessionDaoFactory(Provider<SnappriseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SessionDao get() {
    return provideSessionDao(databaseProvider.get());
  }

  public static DataModule_ProvideSessionDaoFactory create(
      Provider<SnappriseDatabase> databaseProvider) {
    return new DataModule_ProvideSessionDaoFactory(databaseProvider);
  }

  public static SessionDao provideSessionDao(SnappriseDatabase database) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideSessionDao(database));
  }
}
