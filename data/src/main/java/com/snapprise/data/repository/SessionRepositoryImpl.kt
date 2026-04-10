package com.snapprise.data.repository

import com.snapprise.core.common.AppError
import com.snapprise.core.common.AppResult
import com.snapprise.core.model.Session
import com.snapprise.data.db.dao.SessionDao
import com.snapprise.data.db.entity.SessionEntity
import com.snapprise.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(
    private val sessionDao: SessionDao
) : SessionRepository {

    override fun getActiveSession(): Flow<Session?> =
        sessionDao.getActiveSession().map { it?.toDomain() }

    override suspend fun createSession(session: Session): AppResult<Session> =
        try {
            sessionDao.insertSession(SessionEntity.fromDomain(session))
            AppResult.Success(session)
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to create session: ${e.message}"))
        }

    override suspend fun updateSession(session: Session): AppResult<Session> =
        try {
            sessionDao.updateSession(SessionEntity.fromDomain(session))
            AppResult.Success(session)
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to update session: ${e.message}"))
        }

    override suspend fun completeSession(sessionId: String): AppResult<Unit> =
        try {
            val entity = sessionDao.getSessionById(sessionId)
            if (entity != null) {
                sessionDao.updateSession(
                    entity.copy(completedAt = System.currentTimeMillis())
                )
                AppResult.Success(Unit)
            } else {
                AppResult.Failure(AppError.DatabaseError("Session not found: $sessionId"))
            }
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to complete session: ${e.message}"))
        }

    override suspend fun getSession(sessionId: String): AppResult<Session> =
        try {
            val entity = sessionDao.getSessionById(sessionId)
            if (entity != null) {
                AppResult.Success(entity.toDomain())
            } else {
                AppResult.Failure(AppError.DatabaseError("Session not found: $sessionId"))
            }
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to get session: ${e.message}"))
        }

    override suspend fun getAllSessions(): AppResult<List<Session>> =
        try {
            val sessions = sessionDao.getAllSessions().map { it.toDomain() }
            AppResult.Success(sessions)
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to get sessions: ${e.message}"))
        }
}
