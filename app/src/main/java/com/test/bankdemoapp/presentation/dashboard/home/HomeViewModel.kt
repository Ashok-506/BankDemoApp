package com.test.bankdemoapp.presentation.dashboard.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.bankdemoapp.common.ApiError
import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.domain.usecase.home.HomeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeUseCase: HomeUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())

    val uiState: StateFlow<HomeUiState> =
        _uiState.asStateFlow()

    fun getCustomerDetails(custId: Int,forceRefresh: Boolean = false) {
        // Skip API call if data is already loaded and user didn't pull-to-refresh
        if (!forceRefresh && _uiState.value.user != null) return

        // Prevent concurrent duplicate requests
        if (_uiState.value.isLoading) return

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            try {

                when (val result = homeUseCase(custId)) {

                    is ApiResult.Success -> {

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                user = result.data,
                                errorMessage = null
                            )
                        }
                    }

                    is ApiResult.Error -> {

                        val message = when (result.error) {

                            ApiError.Unauthorized ->
                                "Session expired. Please login again"

                            ApiError.Network ->
                                "Please check your internet connection"

                            ApiError.Server ->
                                "Server error. Please try again"

                            ApiError.NotFound ->
                                "Customer details not found"

                            ApiError.Forbidden ->
                                "User don't have permission"

                            ApiError.Unknown ->
                                "Something went wrong"

                            ApiError.BadRequest ->
                                "Invalid request parameters"
                        }

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = message
                            )
                        }
                    }
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Unable to load customer details"
                    )
                }
            }
        }
    }
}
