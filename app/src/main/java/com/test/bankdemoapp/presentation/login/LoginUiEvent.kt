package com.test.bankdemoapp.presentation.login

sealed interface LoginUiEvent {

    data object NavigateToDashboard : LoginUiEvent

}