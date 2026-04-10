package com.snapprise.data.di;

import com.snapprise.data.db.dao.PrintJobDao;
import com.snapprise.domain.repository.PrinterRepository;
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
public final class DataModule_ProvidePrinterRepositoryFactory implements Factory<PrinterRepository> {
  private final Provider<PrintJobDao> printJobDaoProvider;

  public DataModule_ProvidePrinterRepositoryFactory(Provider<PrintJobDao> printJobDaoProvider) {
    this.printJobDaoProvider = printJobDaoProvider;
  }

  @Override
  public PrinterRepository get() {
    return providePrinterRepository(printJobDaoProvider.get());
  }

  public static DataModule_ProvidePrinterRepositoryFactory create(
      Provider<PrintJobDao> printJobDaoProvider) {
    return new DataModule_ProvidePrinterRepositoryFactory(printJobDaoProvider);
  }

  public static PrinterRepository providePrinterRepository(PrintJobDao printJobDao) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.providePrinterRepository(printJobDao));
  }
}
