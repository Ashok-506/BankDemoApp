package com.test.bankdemoapp.presentation.login

import com.test.bankdemoapp.domain.model.LoginUser

data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val errorMessage: String? = null,
    val user: LoginUser? = null
)