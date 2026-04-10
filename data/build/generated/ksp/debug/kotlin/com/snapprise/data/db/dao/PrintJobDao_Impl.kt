package com.snapprise.`data`.db.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.snapprise.`data`.db.entity.PrintJobEntity
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PrintJobDao_Impl(
  __db: RoomDatabase,
) : PrintJobDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPrintJobEntity: EntityInsertAdapter<PrintJobEntity>

  private val __updateAdapterOfPrintJobEntity: EntityDeleteOrUpdateAdapter<PrintJobEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfPrintJobEntity = object : EntityInsertAdapter<PrintJobEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `print_jobs` (`id`,`sessionId`,`filmType`,`printMode`,`status`,`copies`,`createdAt`,`completedAt`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PrintJobEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.sessionId)
        statement.bindText(3, entity.filmType)
        statement.bindText(4, entity.printMode)
        statement.bindText(5, entity.status)
        statement.bindLong(6, entity.copies.toLong())
        statement.bindLong(7, entity.createdAt)
        val _tmpCompletedAt: Long? = entity.completedAt
        if (_tmpCompletedAt == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpCompletedAt)
        }
      }
    }
    this.__updateAdapterOfPrintJobEntity = object : EntityDeleteOrUpdateAdapter<PrintJobEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `print_jobs` SET `id` = ?,`sessionId` = ?,`filmType` = ?,`printMode` = ?,`status` = ?,`copies` = ?,`createdAt` = ?,`completedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PrintJobEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.sessionId)
        statement.bindText(3, entity.filmType)
        statement.bindText(4, entity.printMode)
        statement.bindText(5, entity.status)
        statement.bindLong(6, entity.copies.toLong())
        statement.bindLong(7, entity.createdAt)
        val _tmpCompletedAt: Long? = entity.completedAt
        if (_tmpCompletedAt == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpCompletedAt)
        }
        statement.bindText(9, entity.id)
      }
    }
  }

  public override suspend fun insertPrintJob(printJob: PrintJobEntity): Unit =
      performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPrintJobEntity.insert(_connection, printJob)
  }

  public override suspend fun updatePrintJob(printJob: PrintJobEntity): Unit =
      performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfPrintJobEntity.handle(_connection, printJob)
  }

  public override fun getAllPrintJobs(): Flow<List<PrintJobEntity>> {
    val _sql: String = "SELECT * FROM print_jobs ORDER BY createdAt DESC"
    return createFlow(__db, false, arrayOf("print_jobs")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSessionId: Int = getColumnIndexOrThrow(_stmt, "sessionId")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _columnIndexOfCopies: Int = getColumnIndexOrThrow(_stmt, "copies")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: MutableList<PrintJobEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PrintJobEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpSessionId: String
          _tmpSessionId = _stmt.getText(_columnIndexOfSessionId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpStatus: String
          _tmpStatus = _stmt.getText(_columnIndexOfStatus)
          val _tmpCopies: Int
          _tmpCopies = _stmt.getLong(_columnIndexOfCopies).toInt()
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _item =
              PrintJobEntity(_tmpId,_tmpSessionId,_tmpFilmType,_tmpPrintMode,_tmpStatus,_tmpCopies,_tmpCreatedAt,_tmpCompletedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getPrintJobById(id: String): PrintJobEntity? {
    val _sql: String = "SELECT * FROM print_jobs WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSessionId: Int = getColumnIndexOrThrow(_stmt, "sessionId")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _columnIndexOfCopies: Int = getColumnIndexOrThrow(_stmt, "copies")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: PrintJobEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpSessionId: String
          _tmpSessionId = _stmt.getText(_columnIndexOfSessionId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpStatus: String
          _tmpStatus = _stmt.getText(_columnIndexOfStatus)
          val _tmpCopies: Int
          _tmpCopies = _stmt.getLong(_columnIndexOfCopies).toInt()
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _result =
              PrintJobEntity(_tmpId,_tmpSessionId,_tmpFilmType,_tmpPrintMode,_tmpStatus,_tmpCopies,_tmpCreatedAt,_tmpCompletedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getPrintJobsByStatus(status: String): Flow<List<PrintJobEntity>> {
    val _sql: String = "SELECT * FROM print_jobs WHERE status = ? ORDER BY createdAt ASC"
    return createFlow(__db, false, arrayOf("print_jobs")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, status)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSessionId: Int = getColumnIndexOrThrow(_stmt, "sessionId")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _columnIndexOfCopies: Int = getColumnIndexOrThrow(_stmt, "copies")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: MutableList<PrintJobEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PrintJobEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpSessionId: String
          _tmpSessionId = _stmt.getText(_columnIndexOfSessionId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpStatus: String
          _tmpStatus = _stmt.getText(_columnIndexOfStatus)
          val _tmpCopies: Int
          _tmpCopies = _stmt.getLong(_columnIndexOfCopies).toInt()
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _item =
              PrintJobEntity(_tmpId,_tmpSessionId,_tmpFilmType,_tmpPrintMode,_tmpStatus,_tmpCopies,_tmpCreatedAt,_tmpCompletedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getPrintCountBetween(from: Long, to: Long): Int {
    val _sql: String = "SELECT COUNT(*) FROM print_jobs WHERE createdAt BETWEEN ? AND ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, from)
        _argIndex = 2
        _stmt.bindLong(_argIndex, to)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deletePrintJob(id: String) {
    val _sql: String = "DELETE FROM print_jobs WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
