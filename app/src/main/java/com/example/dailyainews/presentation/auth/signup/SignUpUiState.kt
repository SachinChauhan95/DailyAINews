package com.example.dailyainews.presentation.auth.signup

import com.example.dailyainews.domain.auth.AuthField
import com.example.dailyainews.presentation.model.Gender

data class SignUpFormState(
    val username: String = "",
    val password: String = "",
    val age: String = "",
    val gender: Gender? = null,
    val isGenderMenuExpanded: Boolean = false,
    val fieldErrors: Map<AuthField, String> = emptyMap(),
    val isSubmitting: Boolean = false,
    val formError: String? = null,
)
