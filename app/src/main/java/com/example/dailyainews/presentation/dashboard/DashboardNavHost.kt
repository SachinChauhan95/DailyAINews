package com.example.dailyainews.presentation.dashboard

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dailyainews.presentation.navigation.MainScreen
import com.example.dailyainews.presentation.navigation.RootDestinations
import com.example.dailyainews.presentation.profile.ProfileScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isProfile = currentRoute == RootDestinations.PROFILE

    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets(0.dp), // Remove default insets to prevent double padding
        topBar = {
            if (isProfile) {
                TopAppBar(
                    title = { Text("Profile") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                            )
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = RootDestinations.DASHBOARD_MAIN,
            modifier = Modifier.padding(if (isProfile) innerPadding else WindowInsets(0.dp).asPaddingValues()),
        ) {
            composable(RootDestinations.DASHBOARD_MAIN) {
                MainScreen(
                    onProfileClick = { navController.navigate(RootDestinations.PROFILE) },
                )
            }
            composable(RootDestinations.PROFILE) {
                ProfileScreen()
            }
        }
    }
}
