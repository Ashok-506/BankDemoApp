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
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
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

                    // Error handling
                    if (!state.errorMessage.isNullOrBlank()) {
                        binding.tvError.text = state.errorMessage
                        binding.tvError.visibility = View.VISIBLE
                        binding.profileMain.visibility = View.GONE
                    } else {
                        binding.tvError.visibility = View.GONE
                    }

                    if (state.isLoading) {
                        binding.progressBar.visibility = View.VISIBLE
                    } else {
                        binding.progressBar.visibility = View.GONE
                    }

                    // Bind complete HomeModel + unmasked BankAccount details
                    val user = state.user
                    val account = user?.acctList?.getOrNull(0)

                    if (user != null && account != null) {
                        binding.profileMain.visibility = View.VISIBLE


                        binding.tvAccountType.text = account.accountType
                        binding.tvIfsc.text = account.ifsc
                        binding.tvBranch.text = account.branch
                        binding.tvAccountNumber.text = account.accountNumber


                        binding.tvFullName.text = user.customerName
                        binding.tvDob.text = account.dob
                        binding.tvMobile.text = user.phone
                        binding.tvCustomerId.text = "Customer ID: "+account.accountId
                        binding.tvEmail.text = user.email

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