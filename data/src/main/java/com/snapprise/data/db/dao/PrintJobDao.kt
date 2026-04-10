package com.snapprise.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.snapprise.data.db.entity.PrintJobEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PrintJobDao {

    @Query("SELECT * FROM print_jobs ORDER BY createdAt DESC")
    fun getAllPrintJobs(): Flow<List<PrintJobEntity>>

    @Query("SELECT * FROM print_jobs WHERE id = :id")
    suspend fun getPrintJobById(id: String): PrintJobEntity?

    @Query("SELECT * FROM print_jobs WHERE status = :status ORDER BY createdAt ASC")
    fun getPrintJobsByStatus(status: String): Flow<List<PrintJobEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrintJob(printJob: PrintJobEntity)

    @Update
    suspend fun updatePrintJob(printJob: PrintJobEntity)

    @Query("DELETE FROM print_jobs WHERE id = :id")
    suspend fun deletePrintJob(id: String)

    @Query("SELECT COUNT(*) FROM print_jobs WHERE createdAt BETWEEN :from AND :to")
    suspend fun getPrintCountBetween(from: Long, to: Long): Int
}
