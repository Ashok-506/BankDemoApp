package com.test.bankdemoapp.presentation.dashboard.profile


import androidx.lifecycle.ViewModel
import com.test.bankdemoapp.domain.model.HomeModel
import com.test.bankdemoapp.presentation.dashboard.home.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


@HiltViewModel
class SharedAccountViewModel @Inject constructor() : ViewModel() {

    private var masterHomeModel: HomeModel? = null

    private val _accountDetailsData =
        MutableStateFlow(HomeUiState(isLoading = true))

    val accountDetailsData: StateFlow<HomeUiState> =
        _accountDetailsData.asStateFlow()

    private val _profileData =
        MutableStateFlow(HomeUiState(isLoading = true))

    val profileData: StateFlow<HomeUiState> =
        _profileData.asStateFlow()

    // Called when HomeFragment receives customer data.
    fun saveMasterData(data: HomeModel) {

        masterHomeModel = data

        // Update Profile automatically if it is waiting
        // for customer data or already displaying data.
        if (_profileData.value.isLoading ||
            _profileData.value.user != null
        ) {
            loadProfileDefault()
        }
    }

    // Display selected account details.
    fun showAccountDetails(accountId: String) {

        val customer = masterHomeModel

        if (customer == null) {
            _accountDetailsData.value = HomeUiState(
                errorMessage = "Customer data is unavailable"
            )
            return
        }

        val selectedAccount = customer.acctList
            .firstOrNull { it.accountId == accountId }

        if (selectedAccount == null) {
            _accountDetailsData.value = HomeUiState(
                errorMessage = "Account details not found"
            )
            return
        }

        _accountDetailsData.value = HomeUiState(
            isLoading = false,
            user = customer.copy(
                acctList = listOf(selectedAccount)
            )
        )
    }

    // Display Profile information.
    fun loadProfileDefault() {

        val customer = masterHomeModel

        if (customer == null) {
            _profileData.value = HomeUiState(
                isLoading = true
            )
            return
        }

        val selectedAccount =
            customer.acctList.firstOrNull {
                it.accountType.equals(
                    "Savings Account",
                    ignoreCase = true
                )
            } ?: customer.acctList.firstOrNull()

        if (selectedAccount == null) {
            _profileData.value = HomeUiState(
                errorMessage = "No account information available"
            )
            return
        }

        _profileData.value = HomeUiState(
            isLoading = false,
            user = customer.copy(
                acctList = listOf(selectedAccount)
            )
        )
    }
}

