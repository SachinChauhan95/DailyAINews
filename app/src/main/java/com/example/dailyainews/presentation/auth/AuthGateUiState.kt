package com.example.dailyainews.presentation.auth

import com.example.dailyainews.presentation.model.UserProfile

sealed interface AuthGateUiState {
    data object Loading : AuthGateUiState

    data object Unauthenticated : AuthGateUiState

    data class Authenticated(val user: UserProfile) : AuthGateUiState
}
