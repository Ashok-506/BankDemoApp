package com.test.bankdemoapp.presentation.dashboard.home

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SharedDashboardViewModel @Inject constructor() : ViewModel() {

    private val _shouldRefreshHome = MutableStateFlow(false)
    val shouldRefreshHome: StateFlow<Boolean> = _shouldRefreshHome.asStateFlow()

    fun triggerHomeRefresh() {
        _shouldRefreshHome.update { true }
    }

    fun consumeHomeRefresh() {
        _shouldRefreshHome.update { false }
    }
}
