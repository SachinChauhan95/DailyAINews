package com.example.dailyainews.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dailyainews.presentation.auth.AuthGateUiState
import com.example.dailyainews.presentation.auth.AuthGateViewModel
import com.example.dailyainews.presentation.auth.AuthScreen
import com.example.dailyainews.presentation.dashboard.DashboardNavHost

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    authGateViewModel: AuthGateViewModel = hiltViewModel(),
) {
    val gateState by authGateViewModel.uiState.collectAsStateWithLifecycle()

    when (val state = gateState) {
        AuthGateUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        }
        AuthGateUiState.Unauthenticated -> {
            AuthScreen(modifier = modifier)
        }
        is AuthGateUiState.Authenticated -> {
            DashboardNavHost(modifier = modifier)
        }
    }
}
