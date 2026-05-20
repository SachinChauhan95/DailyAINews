package com.example.dailyainews.data.repository.auth

import com.example.dailyainews.domain.auth.AuthResult
import com.example.dailyainews.domain.auth.AuthSession
import com.example.dailyainews.presentation.model.Gender
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun observeSession(): Flow<AuthSession>

    suspend fun signUp(
        username: String,
        password: String,
        age: Int,
        gender: Gender,
    ): AuthResult

    suspend fun login(username: String, password: String): AuthResult

    suspend fun logout()
}
