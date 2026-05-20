package com.example.dailyainews.domain.auth

import com.example.dailyainews.presentation.model.Gender
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthValidator @Inject constructor() {

    fun validateLogin(username: String, password: String): ValidationResult {
        val errors = mutableMapOf<AuthField, String>()
        validateUsername(username)?.let { errors[AuthField.USERNAME] = it }
        if (password.isBlank()) {
            errors[AuthField.PASSWORD] = "Password is required"
        }
        return toResult(errors)
    }

    fun validateSignUp(
        username: String,
        password: String,
        ageInput: String,
        gender: Gender?,
    ): ValidationResult {
        val errors = mutableMapOf<AuthField, String>()
        validateUsername(username)?.let { errors[AuthField.USERNAME] = it }
        validatePassword(password)?.let { errors[AuthField.PASSWORD] = it }
        validateAge(ageInput)?.let { errors[AuthField.AGE] = it }
        if (gender == null) {
            errors[AuthField.GENDER] = "Please select a gender"
        }
        return toResult(errors)
    }

    fun parseAge(ageInput: String): Int? = ageInput.trim().toIntOrNull()

    private fun validateUsername(username: String): String? {
        val trimmed = username.trim()
        return when {
            trimmed.isBlank() -> "Username is required"
            trimmed.length < 3 -> "Username must be at least 3 characters"
            trimmed.length > 20 -> "Username must be at most 20 characters"
            !trimmed.matches(USERNAME_PATTERN) -> "Username may only contain letters, numbers, and underscore"
            else -> null
        }
    }

    private fun validatePassword(password: String): String? = when {
        password.isBlank() -> "Password is required"
        password.length < 8 -> "Password must be at least 8 characters"
        !password.any { it.isUpperCase() } -> "Password must contain an uppercase letter"
        !password.any { it.isLowerCase() } -> "Password must contain a lowercase letter"
        !password.any { it.isDigit() } -> "Password must contain a number"
        else -> null
    }

    private fun validateAge(ageInput: String): String? {
        val trimmed = ageInput.trim()
        if (trimmed.isBlank()) return "Age is required"
        val age = trimmed.toIntOrNull()
            ?: return "Age must be a valid number"
        return when {
            age < 13 -> "You must be at least 13 years old"
            age > 120 -> "Please enter a valid age"
            else -> null
        }
    }

    private fun toResult(errors: Map<AuthField, String>): ValidationResult =
        if (errors.isEmpty()) ValidationResult.Valid else ValidationResult.Invalid(errors)

    companion object {
        private val USERNAME_PATTERN = Regex("^[a-zA-Z0-9_]+$")
    }
}
