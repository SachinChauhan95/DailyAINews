package com.example.dailyainews.presentation.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dailyainews.domain.auth.AuthField
import com.example.dailyainews.presentation.auth.login.LoginFormState
import com.example.dailyainews.presentation.auth.login.LoginViewModel
import com.example.dailyainews.presentation.auth.signup.SignUpFormState
import com.example.dailyainews.presentation.auth.signup.SignUpViewModel
import com.example.dailyainews.presentation.model.Gender

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = hiltViewModel(),
    signUpViewModel: SignUpViewModel = hiltViewModel(),
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val loginState by loginViewModel.formState.collectAsStateWithLifecycle()
    val signUpState by signUpViewModel.formState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Daily AI News") })
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Login") },
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Sign Up") },
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
            ) {
                when (selectedTab) {
                    0 -> LoginForm(
                        state = loginState,
                        onUsernameChange = loginViewModel::onUsernameChange,
                        onPasswordChange = loginViewModel::onPasswordChange,
                        onSubmit = loginViewModel::submitLogin,
                    )
                    1 -> SignUpForm(
                        state = signUpState,
                        onUsernameChange = signUpViewModel::onUsernameChange,
                        onPasswordChange = signUpViewModel::onPasswordChange,
                        onAgeChange = signUpViewModel::onAgeChange,
                        onGenderSelected = signUpViewModel::onGenderSelected,
                        onGenderMenuExpandedChange = signUpViewModel::onGenderMenuExpandedChange,
                        onSubmit = signUpViewModel::submitSignUp,
                    )
                }
            }
        }
    }
}

@Composable
private fun LoginForm(
    state: LoginFormState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmit: () -> Unit,
) {
    Text(
        text = "Welcome back",
        style = MaterialTheme.typography.headlineSmall,
    )
    Text(
        text = "Sign in to continue to your dashboard",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 4.dp, bottom = 24.dp),
    )
    OutlinedTextField(
        value = state.username,
        onValueChange = onUsernameChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Username") },
        singleLine = true,
        isError = state.fieldErrors.containsKey(AuthField.USERNAME),
        supportingText = state.fieldErrors[AuthField.USERNAME]?.let { { Text(it) } },
    )
    OutlinedTextField(
        value = state.password,
        onValueChange = onPasswordChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        isError = state.fieldErrors.containsKey(AuthField.PASSWORD),
        supportingText = state.fieldErrors[AuthField.PASSWORD]?.let { { Text(it) } },
    )
    state.formError?.let { error ->
        Text(
            text = error,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
    AuthSubmitButton(
        text = "Login",
        isSubmitting = state.isSubmitting,
        onClick = onSubmit,
        modifier = Modifier.padding(top = 24.dp),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SignUpForm(
    state: SignUpFormState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onGenderSelected: (Gender) -> Unit,
    onGenderMenuExpandedChange: (Boolean) -> Unit,
    onSubmit: () -> Unit,
) {
    Text(
        text = "Create account",
        style = MaterialTheme.typography.headlineSmall,
    )
    Text(
        text = "Register to access your dashboard",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 4.dp, bottom = 24.dp),
    )
    OutlinedTextField(
        value = state.username,
        onValueChange = onUsernameChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Username") },
        singleLine = true,
        isError = state.fieldErrors.containsKey(AuthField.USERNAME),
        supportingText = state.fieldErrors[AuthField.USERNAME]?.let { { Text(it) } },
    )
    OutlinedTextField(
        value = state.password,
        onValueChange = onPasswordChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        isError = state.fieldErrors.containsKey(AuthField.PASSWORD),
        supportingText = {
            val error = state.fieldErrors[AuthField.PASSWORD]
            Text(error ?: "Min 8 chars, upper, lower, and number")
        },
    )
    OutlinedTextField(
        value = state.age,
        onValueChange = onAgeChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        label = { Text("Age") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = state.fieldErrors.containsKey(AuthField.AGE),
        supportingText = state.fieldErrors[AuthField.AGE]?.let { { Text(it) } },
    )
    ExposedDropdownMenuBox(
        expanded = state.isGenderMenuExpanded,
        onExpandedChange = onGenderMenuExpandedChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
    ) {
        OutlinedTextField(
            value = state.gender?.displayName.orEmpty(),
            onValueChange = {},
            readOnly = true,
            label = { Text("Gender") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = state.isGenderMenuExpanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            isError = state.fieldErrors.containsKey(AuthField.GENDER),
            supportingText = state.fieldErrors[AuthField.GENDER]?.let { { Text(it) } },
        )
        ExposedDropdownMenu(
            expanded = state.isGenderMenuExpanded,
            onDismissRequest = { onGenderMenuExpandedChange(false) },
        ) {
            Gender.entries.forEach { gender ->
                DropdownMenuItem(
                    text = { Text(gender.displayName) },
                    onClick = { onGenderSelected(gender) },
                )
            }
        }
    }
    state.formError?.let { error ->
        Text(
            text = error,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
    AuthSubmitButton(
        text = "Sign Up",
        isSubmitting = state.isSubmitting,
        onClick = onSubmit,
        modifier = Modifier.padding(top = 24.dp),
    )
}

@Composable
private fun AuthSubmitButton(
    text: String,
    isSubmitting: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        enabled = !isSubmitting,
        modifier = modifier.fillMaxWidth(),
    ) {
        if (isSubmitting) {
            CircularProgressIndicator(
                modifier = Modifier.padding(4.dp),
                strokeWidth = 2.dp,
            )
        } else {
            Text(text)
        }
    }
}
