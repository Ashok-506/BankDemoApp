package com.test.bankdemoapp.presentation.dashboard.profile


import androidx.lifecycle.ViewModel
import com.test.bankdemoapp.data.remote.dashboard.BankAccount
import com.test.bankdemoapp.domain.model.HomeModel
import com.test.bankdemoapp.presentation.dashboard.home.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject



@HiltViewModel
class SharedAccountViewModel @Inject constructor() : ViewModel() {

    companion object {
        const val SCREEN_PROFILE = "PROFILE"
        const val SCREEN_ACCOUNT_DETAILS = "ACCOUNT_DETAILS"
    }

    // Stores the full, unfiltered HomeModel from HomeFragment
    private var masterHomeModel: HomeModel? = null

    // 1. StateFlow specifically for Account Details screen
    private val _accountDetailsData = MutableStateFlow(HomeUiState(isLoading = true))
    val accountDetailsData: StateFlow<HomeUiState> = _accountDetailsData.asStateFlow()

    // 2. StateFlow specifically for Profile screen
    private val _profileData = MutableStateFlow(HomeUiState(isLoading = true))
    val profileData: StateFlow<HomeUiState> = _profileData.asStateFlow()

    // Call this once when HomeFragment loads the full API response
    fun saveMasterData(data: HomeModel?) {
        masterHomeModel = data
    }

    fun setAccountData(
        data: HomeModel?,
        accountDetails: BankAccount?,
        acctTYpe: String?,
        screen: String
    ) {
        // Fallback to masterHomeModel if the caller passed a previously filtered or null object
        val sourceData = masterHomeModel ?: data

        // Pick the target StateFlow based on the screen parameter
        val targetFlow = if (screen == SCREEN_PROFILE) _profileData else _accountDetailsData

        if (data == null) {
            targetFlow.update {
                it.copy(isLoading = false, errorMessage = "Account data is unavailable")
            }
            return
        }
        var updatedData : HomeModel? = null
        if (screen == SCREEN_ACCOUNT_DETAILS){
            updatedData = data.copy(acctList = data.acctList.filter { it.accountId == accountDetails?.accountId })
        }else if (screen == SCREEN_PROFILE){
            updatedData = data.copy(acctList = data.acctList.filter { it.accountType == acctTYpe })
        }

        targetFlow.update { currentState ->
            currentState.copy(
                isLoading = false,
                errorMessage = null,
                user = updatedData
            )
        }
    }

    // Helper for your BottomNavigationView click in DashboardActivity
    fun loadProfileDefault() {
        val fullData = masterHomeModel
        val firstAccount = fullData?.acctList?.getOrNull(0)
        setAccountData(
            data = fullData,
            accountDetails = firstAccount,
            acctTYpe = "Savings Account",
            screen = SCREEN_PROFILE
        )
    }
}

