package com.example.dailyainews.presentation.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyainews.data.repository.auth.AuthRepository
import com.example.dailyainews.domain.auth.AuthField
import com.example.dailyainews.domain.auth.AuthResult
import com.example.dailyainews.domain.auth.AuthValidator
import com.example.dailyainews.domain.auth.ValidationResult
import com.example.dailyainews.presentation.model.Gender
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val authValidator: AuthValidator,
) : ViewModel() {

    private val _formState = MutableStateFlow(SignUpFormState())
    val formState: StateFlow<SignUpFormState> = _formState.asStateFlow()

    fun onUsernameChange(value: String) {
        _formState.update { it.copy(username = value, fieldErrors = it.fieldErrors - AuthField.USERNAME, formError = null) }
    }

    fun onPasswordChange(value: String) {
        _formState.update { it.copy(password = value, fieldErrors = it.fieldErrors - AuthField.PASSWORD, formError = null) }
    }

    fun onAgeChange(value: String) {
        _formState.update { it.copy(age = value.filter { char -> char.isDigit() }, fieldErrors = it.fieldErrors - AuthField.AGE, formError = null) }
    }

    fun onGenderSelected(gender: Gender) {
        _formState.update {
            it.copy(
                gender = gender,
                isGenderMenuExpanded = false,
                fieldErrors = it.fieldErrors - AuthField.GENDER,
                formError = null,
            )
        }
    }

    fun onGenderMenuExpandedChange(expanded: Boolean) {
        _formState.update { it.copy(isGenderMenuExpanded = expanded) }
    }

    fun submitSignUp() {
        val current = _formState.value
        when (val validation = authValidator.validateSignUp(
            username = current.username,
            password = current.password,
            ageInput = current.age,
            gender = current.gender,
        )) {
            is ValidationResult.Invalid -> {
                _formState.update { it.copy(fieldErrors = validation.fieldErrors) }
                return
            }
            ValidationResult.Valid -> Unit
        }

        val age = authValidator.parseAge(current.age) ?: return
        val gender = current.gender ?: return

        viewModelScope.launch {
            _formState.update { it.copy(isSubmitting = true, formError = null) }
            try {
                when (val result = authRepository.signUp(
                    username = current.username,
                    password = current.password,
                    age = age,
                    gender = gender,
                )) {
                    is AuthResult.Success -> {
                        _formState.update { SignUpFormState() }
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
                Timber.e(e, "Sign up failed")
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
