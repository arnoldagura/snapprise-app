package com.snapprise.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.snapprise.data.db.dao.PrintJobDao
import com.snapprise.data.db.dao.SessionDao
import com.snapprise.data.db.entity.PrintJobEntity
import com.snapprise.data.db.entity.SessionEntity

@Database(
    entities = [
        PrintJobEntity::class,
        SessionEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class SnappriseDatabase : RoomDatabase() {
    abstract fun printJobDao(): PrintJobDao
    abstract fun sessionDao(): SessionDao
}
