package com.test.bankdemoapp.presentation.dashboard.home

import com.test.bankdemoapp.domain.model.HomeModel

data class HomeUiState(

    val isLoading: Boolean = false,

    val errorMessage: String? = null,

    val user: HomeModel? = null
)