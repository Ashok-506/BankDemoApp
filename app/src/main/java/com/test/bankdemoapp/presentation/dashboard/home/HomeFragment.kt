package com.test.bankdemoapp.presentation.dashboard.home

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
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.test.bankdemoapp.R
import com.test.bankdemoapp.databinding.FragmentHomeBinding
import com.test.bankdemoapp.domain.model.HomeModel
import com.test.bankdemoapp.presentation.dashboard.profile.SharedAccountViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    companion object {
        fun newInstance() = HomeFragment()
    }

    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()
    private val sharedViewModel: SharedDashboardViewModel by activityViewModels()

    private val sharedAccountViewModel: SharedAccountViewModel by activityViewModels()
    var homeModel : HomeModel?=null
    private lateinit var accountAdapter: AccountListAdapter

    // Automatically parses arguments passed to HomeFragment via Safe Args
    private val args: HomeFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //val customerId = arguments?.getInt("customerId", -1) ?: -1
        val customerId = args.customerId // Type-safe Int!

        // Setup RecyclerView & SwipeRefreshLayout
        setupRecyclerView()
        binding.swipeRefreshLayout.setOnRefreshListener {
            if (customerId != -1) {
                viewModel.getCustomerDetails(customerId, forceRefresh = true)
            } else {
                binding.swipeRefreshLayout.isRefreshing = false
            }
        }

        // Observe UI state
        observeUiState()
        // Listen for payment completion from other tabs
        observePaymentRefresh(customerId)
        // Initial load (uses cache if already loaded)
        if (customerId != -1) {
            viewModel.getCustomerDetails(customerId, forceRefresh = false)
        }

    }

    private fun setupRecyclerView() {
        accountAdapter = AccountListAdapter { clickedAccount ->
            // Handle account click

            sharedAccountViewModel.setAccountData(
                data = homeModel,
                accountDetails = clickedAccount,
                acctTYpe = clickedAccount.accountType,
                screen = SharedAccountViewModel.SCREEN_ACCOUNT_DETAILS
            )
            findNavController().navigate(R.id.actionHomeToAccountDetails)

        }
        binding.rvAccounts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = accountAdapter
        }
    }

    private fun observePaymentRefresh(customerId: Int) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedViewModel.shouldRefreshHome.collect { needsRefresh ->
                    if (needsRefresh && customerId != -1) {
                        viewModel.getCustomerDetails(customerId, forceRefresh = true)
                        sharedViewModel.consumeHomeRefresh()
                    }
                }
            }
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    // 1. Loading & SwipeRefreshLayout sync
                    if (state.isLoading) {
                        if (!binding.swipeRefreshLayout.isRefreshing) {
                            binding.progressBar.visibility = View.VISIBLE
                        }
                    } else {
                        binding.progressBar.visibility = View.GONE
                        binding.swipeRefreshLayout.isRefreshing = false
                    }

                    // 2. Error handling
                    if (!state.errorMessage.isNullOrBlank()) {
                        binding.tvError.text = state.errorMessage
                        binding.tvError.visibility = View.VISIBLE
                    } else {
                        binding.tvError.visibility = View.GONE
                    }

                    // 3. Success: Update Welcome Card & RecyclerView
                    if (state.user != null) {
                        binding.cardWelcome.visibility = View.VISIBLE
                        binding.tvWelcome.text = "Welcome back, ${state.user.customerName}!"
                        binding.tvUsername.text = state.user.username
                        binding.tvEmail.text = state.user.email

                        accountAdapter.submitList(state.user.acctList)
                        homeModel = state.user
                        sharedAccountViewModel.saveMasterData(state.user)
                    } else {
                        binding.cardWelcome.visibility = View.GONE
                    }
                }
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}