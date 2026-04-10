package com.snapprise.`data`.db.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.snapprise.`data`.db.entity.SessionEntity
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
public class SessionDao_Impl(
  __db: RoomDatabase,
) : SessionDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSessionEntity: EntityInsertAdapter<SessionEntity>

  private val __updateAdapterOfSessionEntity: EntityDeleteOrUpdateAdapter<SessionEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfSessionEntity = object : EntityInsertAdapter<SessionEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `sessions` (`id`,`filmType`,`layoutType`,`paymentMethod`,`printMode`,`createdAt`,`completedAt`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SessionEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.filmType)
        statement.bindText(3, entity.layoutType)
        val _tmpPaymentMethod: String? = entity.paymentMethod
        if (_tmpPaymentMethod == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpPaymentMethod)
        }
        statement.bindText(5, entity.printMode)
        statement.bindLong(6, entity.createdAt)
        val _tmpCompletedAt: Long? = entity.completedAt
        if (_tmpCompletedAt == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpCompletedAt)
        }
      }
    }
    this.__updateAdapterOfSessionEntity = object : EntityDeleteOrUpdateAdapter<SessionEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `sessions` SET `id` = ?,`filmType` = ?,`layoutType` = ?,`paymentMethod` = ?,`printMode` = ?,`createdAt` = ?,`completedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SessionEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.filmType)
        statement.bindText(3, entity.layoutType)
        val _tmpPaymentMethod: String? = entity.paymentMethod
        if (_tmpPaymentMethod == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpPaymentMethod)
        }
        statement.bindText(5, entity.printMode)
        statement.bindLong(6, entity.createdAt)
        val _tmpCompletedAt: Long? = entity.completedAt
        if (_tmpCompletedAt == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpCompletedAt)
        }
        statement.bindText(8, entity.id)
      }
    }
  }

  public override suspend fun insertSession(session: SessionEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfSessionEntity.insert(_connection, session)
  }

  public override suspend fun updateSession(session: SessionEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfSessionEntity.handle(_connection, session)
  }

  public override fun getActiveSession(): Flow<SessionEntity?> {
    val _sql: String =
        "SELECT * FROM sessions WHERE completedAt IS NULL ORDER BY createdAt DESC LIMIT 1"
    return createFlow(__db, false, arrayOf("sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfLayoutType: Int = getColumnIndexOrThrow(_stmt, "layoutType")
        val _columnIndexOfPaymentMethod: Int = getColumnIndexOrThrow(_stmt, "paymentMethod")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: SessionEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpLayoutType: String
          _tmpLayoutType = _stmt.getText(_columnIndexOfLayoutType)
          val _tmpPaymentMethod: String?
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _tmpPaymentMethod = null
          } else {
            _tmpPaymentMethod = _stmt.getText(_columnIndexOfPaymentMethod)
          }
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _result =
              SessionEntity(_tmpId,_tmpFilmType,_tmpLayoutType,_tmpPaymentMethod,_tmpPrintMode,_tmpCreatedAt,_tmpCompletedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getSessionById(id: String): SessionEntity? {
    val _sql: String = "SELECT * FROM sessions WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfLayoutType: Int = getColumnIndexOrThrow(_stmt, "layoutType")
        val _columnIndexOfPaymentMethod: Int = getColumnIndexOrThrow(_stmt, "paymentMethod")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: SessionEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpLayoutType: String
          _tmpLayoutType = _stmt.getText(_columnIndexOfLayoutType)
          val _tmpPaymentMethod: String?
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _tmpPaymentMethod = null
          } else {
            _tmpPaymentMethod = _stmt.getText(_columnIndexOfPaymentMethod)
          }
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _result =
              SessionEntity(_tmpId,_tmpFilmType,_tmpLayoutType,_tmpPaymentMethod,_tmpPrintMode,_tmpCreatedAt,_tmpCompletedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAllSessions(): List<SessionEntity> {
    val _sql: String = "SELECT * FROM sessions ORDER BY createdAt DESC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfFilmType: Int = getColumnIndexOrThrow(_stmt, "filmType")
        val _columnIndexOfLayoutType: Int = getColumnIndexOrThrow(_stmt, "layoutType")
        val _columnIndexOfPaymentMethod: Int = getColumnIndexOrThrow(_stmt, "paymentMethod")
        val _columnIndexOfPrintMode: Int = getColumnIndexOrThrow(_stmt, "printMode")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfCompletedAt: Int = getColumnIndexOrThrow(_stmt, "completedAt")
        val _result: MutableList<SessionEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SessionEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpFilmType: String
          _tmpFilmType = _stmt.getText(_columnIndexOfFilmType)
          val _tmpLayoutType: String
          _tmpLayoutType = _stmt.getText(_columnIndexOfLayoutType)
          val _tmpPaymentMethod: String?
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _tmpPaymentMethod = null
          } else {
            _tmpPaymentMethod = _stmt.getText(_columnIndexOfPaymentMethod)
          }
          val _tmpPrintMode: String
          _tmpPrintMode = _stmt.getText(_columnIndexOfPrintMode)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpCompletedAt: Long?
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt)
          }
          _item =
              SessionEntity(_tmpId,_tmpFilmType,_tmpLayoutType,_tmpPaymentMethod,_tmpPrintMode,_tmpCreatedAt,_tmpCompletedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getSessionCountBetween(from: Long, to: Long): Int {
    val _sql: String = "SELECT COUNT(*) FROM sessions WHERE createdAt BETWEEN ? AND ?"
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

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
