package com.snapprise.data.di

import android.content.Context
import androidx.room.Room
import com.snapprise.core.common.Constants
import com.snapprise.data.db.SnappriseDatabase
import com.snapprise.data.db.dao.PrintJobDao
import com.snapprise.data.db.dao.SessionDao
import com.snapprise.data.repository.PrinterRepositoryImpl
import com.snapprise.data.repository.SessionRepositoryImpl
import com.snapprise.domain.repository.PrinterRepository
import com.snapprise.domain.repository.SessionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SnappriseDatabase =
        Room.databaseBuilder(
            context,
            SnappriseDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()

    @Provides
    fun providePrintJobDao(database: SnappriseDatabase): PrintJobDao =
        database.printJobDao()

    @Provides
    fun provideSessionDao(database: SnappriseDatabase): SessionDao =
        database.sessionDao()

    @Provides
    @Singleton
    fun providePrinterRepository(printJobDao: PrintJobDao): PrinterRepository =
        PrinterRepositoryImpl(printJobDao)

    @Provides
    @Singleton
    fun provideSessionRepository(sessionDao: SessionDao): SessionRepository =
        SessionRepositoryImpl(sessionDao)
}
