package com.example.dailyainews.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.auth.AuthRepository
import com.example.dailyainews.domain.auth.AuthSession
import com.example.dailyainews.presentation.model.UserProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    val profileState: StateFlow<ProfileUiState> = authRepository.observeSession()
        .map { session ->
            when (session) {
                is AuthSession.Authenticated -> ProfileUiState.Ready(session.user)
                AuthSession.Unauthenticated -> ProfileUiState.SignedOut
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ProfileUiState.Loading,
        )

    fun signOut() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}

sealed interface ProfileUiState {
    data object Loading : ProfileUiState

    data class Ready(val user: UserProfile) : ProfileUiState

    data object SignedOut : ProfileUiState
}
