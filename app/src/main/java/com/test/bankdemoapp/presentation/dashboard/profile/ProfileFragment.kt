package com.test.bankdemoapp.presentation.dashboard.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.test.bankdemoapp.databinding.FragmentProfileBinding
import com.test.bankdemoapp.presentation.dashboard.home.HomeUiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    companion object {
        fun newInstance() = ProfileFragment()
    }

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SharedAccountViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeUiState()
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.profileData.collect { state ->
                    renderProfile(state)
                }
            }
        }
    }

    private fun renderProfile(state: HomeUiState) {

        // Loading
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

        // Error handling
        val hasError = !state.errorMessage.isNullOrBlank()

        binding.tvError.visibility = if (hasError) View.VISIBLE else View.GONE

        binding.tvError.text = state.errorMessage.orEmpty()

        // Extract user and account
        val user = state.user
        val account = user?.acctList?.getOrNull(0)

        // Show profile only when valid data exists and there is no error
        val hasProfile = !hasError && user != null && account != null

        binding.profileMain.visibility = if (hasProfile) View.VISIBLE else View.GONE

        if (!hasProfile) return

        // Bind account information
        binding.tvAccountType.text = account!!.accountType
        binding.tvIfsc.text = account.ifsc
        binding.tvBranch.text = account.branch
        binding.tvAccountNumber.text = account.accountNumber

        // Bind customer information
        binding.tvFullName.text = user!!.customerName
        binding.tvDob.text = account.dob
        binding.tvMobile.text = user.phone
        binding.tvCustomerId.text = "Customer ID: ${account.accountId}"
        binding.tvEmail.text = user.email
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}