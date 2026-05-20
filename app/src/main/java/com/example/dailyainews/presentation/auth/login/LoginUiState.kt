package com.example.dailyainews.presentation.auth.login

import com.example.dailyainews.domain.auth.AuthField

data class LoginFormState(
    val username: String = "",
    val password: String = "",
    val fieldErrors: Map<AuthField, String> = emptyMap(),
    val isSubmitting: Boolean = false,
    val formError: String? = null,
)
