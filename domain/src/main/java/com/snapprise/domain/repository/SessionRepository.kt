package com.snapprise.domain.repository

import com.snapprise.core.common.AppResult
import com.snapprise.core.model.Session
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun getActiveSession(): Flow<Session?>
    suspend fun createSession(session: Session): AppResult<Session>
    suspend fun updateSession(session: Session): AppResult<Session>
    suspend fun completeSession(sessionId: String): AppResult<Unit>
    suspend fun getSession(sessionId: String): AppResult<Session>
    suspend fun getAllSessions(): AppResult<List<Session>>
}
