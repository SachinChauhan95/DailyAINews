package com.example.dailyainews.domain.auth

import com.example.dailyainews.presentation.model.UserProfile

sealed interface AuthResult {
    data class Success(val user: UserProfile) : AuthResult

    data class Failure(val message: String, val fieldErrors: Map<AuthField, String> = emptyMap()) : AuthResult
}
