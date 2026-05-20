package com.example.dailyainews.domain.auth

import com.example.dailyainews.presentation.model.UserProfile

sealed interface AuthSession {
    data object Unauthenticated : AuthSession

    data class Authenticated(val user: UserProfile) : AuthSession
}
