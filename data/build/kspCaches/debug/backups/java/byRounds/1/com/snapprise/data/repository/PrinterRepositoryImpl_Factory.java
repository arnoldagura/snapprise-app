package com.snapprise.data.repository;

import com.snapprise.data.db.dao.PrintJobDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class PrinterRepositoryImpl_Factory implements Factory<PrinterRepositoryImpl> {
  private final Provider<PrintJobDao> printJobDaoProvider;

  public PrinterRepositoryImpl_Factory(Provider<PrintJobDao> printJobDaoProvider) {
    this.printJobDaoProvider = printJobDaoProvider;
  }

  @Override
  public PrinterRepositoryImpl get() {
    return newInstance(printJobDaoProvider.get());
  }

  public static PrinterRepositoryImpl_Factory create(Provider<PrintJobDao> printJobDaoProvider) {
    return new PrinterRepositoryImpl_Factory(printJobDaoProvider);
  }

  public static PrinterRepositoryImpl newInstance(PrintJobDao printJobDao) {
    return new PrinterRepositoryImpl(printJobDao);
  }
}
