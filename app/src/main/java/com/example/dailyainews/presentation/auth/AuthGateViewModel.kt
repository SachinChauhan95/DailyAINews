package com.example.dailyainews.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.auth.AuthRepository
import com.example.dailyainews.domain.auth.AuthSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AuthGateViewModel @Inject constructor(
    authRepository: AuthRepository,
) : ViewModel() {

    val uiState: StateFlow<AuthGateUiState> = authRepository.observeSession()
        .map { session ->
            when (session) {
                AuthSession.Unauthenticated -> AuthGateUiState.Unauthenticated
                is AuthSession.Authenticated -> AuthGateUiState.Authenticated(session.user)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AuthGateUiState.Loading,
        )
}
