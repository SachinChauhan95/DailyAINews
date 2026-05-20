package com.example.dailyainews.presentation.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.auth.AuthRepository
import com.example.dailyainews.domain.auth.AuthField
import com.example.dailyainews.domain.auth.AuthResult
import com.example.dailyainews.domain.auth.AuthValidator
import com.example.dailyainews.domain.auth.ValidationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val authValidator: AuthValidator,
) : ViewModel() {

    private val _formState = MutableStateFlow(LoginFormState())
    val formState: StateFlow<LoginFormState> = _formState.asStateFlow()

    fun onUsernameChange(value: String) {
        _formState.update {
            it.copy(
                username = value,
                fieldErrors = it.fieldErrors - AuthField.USERNAME,
                formError = null,
            )
        }
    }

    fun onPasswordChange(value: String) {
        _formState.update {
            it.copy(
                password = value,
                fieldErrors = it.fieldErrors - AuthField.PASSWORD,
                formError = null,
            )
        }
    }

    fun submitLogin() {
        val current = _formState.value
        when (val validation = authValidator.validateLogin(current.username, current.password)) {
            is ValidationResult.Invalid -> {
                _formState.update { it.copy(fieldErrors = validation.fieldErrors) }
                return
            }
            ValidationResult.Valid -> Unit
        }

        viewModelScope.launch {
            _formState.update { it.copy(isSubmitting = true, formError = null) }
            try {
                when (val result = authRepository.login(current.username, current.password)) {
                    is AuthResult.Success -> {
                        _formState.update { LoginFormState() }
                    }
                    is AuthResult.Failure -> {
                        _formState.update {
                            it.copy(
                                isSubmitting = false,
                                formError = result.message,
                                fieldErrors = result.fieldErrors,
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                Timber.e(e, "Login failed")
                _formState.update {
                    it.copy(
                        isSubmitting = false,
                        formError = "something went wrong !!",
                    )
                }
            }
        }
    }
}
