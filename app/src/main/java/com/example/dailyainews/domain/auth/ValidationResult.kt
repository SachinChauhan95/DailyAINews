package com.example.dailyainews.domain.auth

sealed interface ValidationResult {
    data object Valid : ValidationResult

    data class Invalid(val fieldErrors: Map<AuthField, String>) : ValidationResult
}
