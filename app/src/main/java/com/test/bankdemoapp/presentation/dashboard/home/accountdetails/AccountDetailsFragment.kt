package com.test.bankdemoapp.presentation.dashboard.home.accountdetails

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.test.bankdemoapp.databinding.FragmentAccountDetailsBinding
import com.test.bankdemoapp.presentation.dashboard.profile.SharedAccountViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AccountDetailsFragment : Fragment() {

    private var _binding: FragmentAccountDetailsBinding? = null
    private val binding get() = _binding!!

    //private val viewModel: AccountDetailsViewModel by viewModels()

    private val sharedAccountViewModel: SharedAccountViewModel by activityViewModels()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeUiState()

    }
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedAccountViewModel.accountDetailsData.collect { state ->

                    // Error handling
                    if (!state.errorMessage.isNullOrBlank()) {
                        binding.tvError.text = state.errorMessage
                        binding.tvError.visibility = View.VISIBLE
                    } else {
                        binding.tvError.visibility = View.GONE
                    }

                    // Bind complete HomeModel + unmasked BankAccount details
                    val home = state.user
                    val account = state.user?.acctList?.getOrNull(0)

                    if (home != null && account != null) {
                        binding.cardAccountSummary.visibility = View.VISIBLE
                        binding.cardHolderDetails.visibility = View.VISIBLE

                        // Account summary card (UNMASKED account number)
                        binding.tvAccountType.text = account.accountType
                        binding.tvBalance.text = "${account.currency}${account.balance}"
                        binding.tvFullAccountNumber.text = account.accountNumber


                        // Customer & account holder details from HomeModel
                        binding.tvHolderName.text = home.customerName
                        binding.tvAccountId.text = account.accountId
                        binding.tvCustomerUsername.text = home.username
                        binding.tvCustomerEmail.text = home.email
                        binding.tvCurrency.text = account.currency
                        binding.tvCustomerMobile.text = home.phone
                    }else{
                        binding.cardAccountSummary.visibility = View.GONE
                        binding.cardHolderDetails.visibility = View.GONE
                    }
                }
            }
        }
    }

   /* private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    // Error handling
                    if (!state.errorMessage.isNullOrBlank()) {
                        binding.tvError.text = state.errorMessage
                        binding.tvError.visibility = View.VISIBLE
                        binding.cardAccountSummary.visibility = View.GONE
                        binding.cardHolderDetails.visibility = View.GONE
                    } else {
                        binding.tvError.visibility = View.GONE
                    }

                    // Bind complete HomeModel + unmasked BankAccount details
                    val home = state.homeModel
                    val account = state.selectedAccount

                    if (home != null && account != null) {
                        binding.cardAccountSummary.visibility = View.VISIBLE
                        binding.cardHolderDetails.visibility = View.VISIBLE

                        // Account summary card (UNMASKED account number)
                        binding.tvAccountType.text = account.accountType
                        binding.tvBalance.text = "${account.currency}${account.balance}"
                        binding.tvFullAccountNumber.text = account.accountNumber


                        // Customer & account holder details from HomeModel
                        binding.tvHolderName.text = home.customerName
                        binding.tvAccountId.text = account.accountId
                        binding.tvCustomerUsername.text = home.username
                        binding.tvCustomerEmail.text = home.email
                        binding.tvCurrency.text = account.currency
                        binding.tvCustomerMobile.text = home.phone
                    }
                }
            }
        }
    }*/

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}