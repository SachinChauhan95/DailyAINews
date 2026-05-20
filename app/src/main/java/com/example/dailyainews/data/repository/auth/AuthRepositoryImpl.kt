package com.example.dailyainews.data.repository.auth

import com.example.dailyainews.data.local.AuthLocalDataSource
import com.example.dailyainews.data.local.PasswordHasher
import com.example.dailyainews.data.local.dto.StoredUserDto
import com.example.dailyainews.domain.auth.AuthField
import com.example.dailyainews.domain.auth.AuthResult
import com.example.dailyainews.domain.auth.AuthSession
import com.example.dailyainews.domain.auth.AuthValidator
import com.example.dailyainews.presentation.model.Gender
import com.example.dailyainews.presentation.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val localDataSource: AuthLocalDataSource,
    private val passwordHasher: PasswordHasher,
    private val authValidator: AuthValidator,
) : AuthRepository {

    override fun observeSession(): Flow<AuthSession> =
        combine(
            localDataSource.sessionUsername,
            localDataSource.observeUsers(),
        ) { currentUsername, users ->
            if (currentUsername.isNullOrBlank()) {
                AuthSession.Unauthenticated
            } else {
                val stored = users.find { it.username.equals(currentUsername, ignoreCase = true) }
                if (stored == null) {
                    AuthSession.Unauthenticated
                } else {
                    AuthSession.Authenticated(stored.toProfile())
                }
            }
        }

    override suspend fun signUp(
        username: String,
        password: String,
        age: Int,
        gender: Gender,
    ): AuthResult {
        val validation = authValidator.validateSignUp(
            username = username,
            password = password,
            ageInput = age.toString(),
            gender = gender,
        )
        if (validation is com.example.dailyainews.domain.auth.ValidationResult.Invalid) {
            return AuthResult.Failure(
                message = "Please fix the highlighted fields",
                fieldErrors = validation.fieldErrors,
            )
        }

        val trimmedUsername = username.trim()
        val users = localDataSource.getUsersSnapshot()
        if (users.any { it.username.equals(trimmedUsername, ignoreCase = true) }) {
            return AuthResult.Failure(
                message = "Username is already taken",
                fieldErrors = mapOf(AuthField.USERNAME to "Username is already taken"),
            )
        }

        val salt = passwordHasher.generateSalt()
        val newUser = StoredUserDto(
            username = trimmedUsername,
            passwordHash = passwordHasher.hash(password, salt),
            salt = salt,
            age = age,
            gender = gender.name,
        )
        localDataSource.saveUsers(users + newUser)
        localDataSource.setCurrentUsername(trimmedUsername)
        return AuthResult.Success(newUser.toProfile())
    }

    override suspend fun login(username: String, password: String): AuthResult {
        val validation = authValidator.validateLogin(username, password)
        if (validation is com.example.dailyainews.domain.auth.ValidationResult.Invalid) {
            return AuthResult.Failure(
                message = "Please fix the highlighted fields",
                fieldErrors = validation.fieldErrors,
            )
        }

        val stored = localDataSource.findUser(username.trim())
            ?: return AuthResult.Failure("Invalid username or password")

        if (!passwordHasher.verify(password, stored.salt, stored.passwordHash)) {
            return AuthResult.Failure("Invalid username or password")
        }

        localDataSource.setCurrentUsername(stored.username)
        return AuthResult.Success(stored.toProfile())
    }

    override suspend fun logout() {
        localDataSource.setCurrentUsername(null)
    }

    private fun StoredUserDto.toProfile(): UserProfile = UserProfile(
        username = username,
        age = age,
        gender = Gender.valueOf(gender),
    )
}
