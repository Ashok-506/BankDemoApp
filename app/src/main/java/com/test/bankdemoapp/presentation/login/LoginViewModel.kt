package com.test.bankdemoapp.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.bankdemoapp.common.ApiError
import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.domain.usecase.login.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor (private val loginUseCase: LoginUseCase) : ViewModel() {

    // screen state
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    // One-time UI events
    private val _events = MutableSharedFlow<LoginUiEvent>(
        extraBufferCapacity = 1
    )

    val events: SharedFlow<LoginUiEvent> =
        _events.asSharedFlow()

    fun login(username: String, password: String) {

        // Prevent duplicate API calls
        if (_uiState.value.isLoading) return

        // UI-level validation
        if (username.isBlank() || password.isBlank()) {

            _uiState.update {
                it.copy(
                    usernameError = if (username.isBlank()) {
                        "Enter username"
                    } else null,

                    passwordError = if (password.isBlank()) {
                        "Enter password"
                    } else null,

                    errorMessage = null
                )
            }
            return
        }

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    usernameError = null,
                    passwordError = null,
                    errorMessage = null
                )
            }

            when (
                val result = loginUseCase(
                    username.trim(),
                    password
                )
            ) {

                is ApiResult.Success -> {

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            user = result.data
                        )
                    }
                    // Send one-time navigation event
                    _events.emit(
                        LoginUiEvent.NavigateToDashboard
                    )
                }

                is ApiResult.Error -> {

                    val message = when (result.error) {

                        ApiError.BadRequest ->
                            "Invalid username or password"

                        ApiError.Network ->
                            "Please check your internet connection"

                        ApiError.Server ->
                            "Server error. Please try again"

                        ApiError.Unauthorized ->
                            "You are not authorized"

                        ApiError.NotFound ->
                            "User not found"

                        ApiError.Unknown ->
                            "Something went wrong"
                        ApiError.Forbidden ->
                            "User doesn't have permission"
                    }

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = message
                        )
                    }
                }
            }
        }
    }
}