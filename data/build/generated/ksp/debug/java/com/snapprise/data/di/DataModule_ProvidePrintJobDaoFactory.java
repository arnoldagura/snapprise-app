package com.snapprise.data.di;

import com.snapprise.data.db.SnappriseDatabase;
import com.snapprise.data.db.dao.PrintJobDao;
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
public final class DataModule_ProvidePrintJobDaoFactory implements Factory<PrintJobDao> {
  private final Provider<SnappriseDatabase> databaseProvider;

  public DataModule_ProvidePrintJobDaoFactory(Provider<SnappriseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PrintJobDao get() {
    return providePrintJobDao(databaseProvider.get());
  }

  public static DataModule_ProvidePrintJobDaoFactory create(
      Provider<SnappriseDatabase> databaseProvider) {
    return new DataModule_ProvidePrintJobDaoFactory(databaseProvider);
  }

  public static PrintJobDao providePrintJobDao(SnappriseDatabase database) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.providePrintJobDao(database));
  }
}
