package com.snapprise.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.snapprise.core.model.FilmType
import com.snapprise.core.model.LayoutType
import com.snapprise.core.model.PaymentMethod
import com.snapprise.core.model.PrintMode
import com.snapprise.core.model.Session

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey val id: String,
    val filmType: String,
    val layoutType: String,
    val paymentMethod: String?,
    val printMode: String,
    val createdAt: Long,
    val completedAt: Long?
) {
    fun toDomain(): Session = Session(
        id = id,
        filmType = FilmType.valueOf(filmType),
        layoutType = LayoutType.valueOf(layoutType),
        paymentMethod = paymentMethod?.let { PaymentMethod.valueOf(it) },
        printMode = PrintMode.valueOf(printMode),
        createdAt = createdAt,
        completedAt = completedAt
    )

    companion object {
        fun fromDomain(session: Session): SessionEntity = SessionEntity(
            id = session.id,
            filmType = session.filmType.name,
            layoutType = session.layoutType.name,
            paymentMethod = session.paymentMethod?.name,
            printMode = session.printMode.name,
            createdAt = session.createdAt,
            completedAt = session.completedAt
        )
    }
}
