package com.test.bankdemoapp.presentation.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.test.bankdemoapp.R
import com.test.bankdemoapp.databinding.ActivityLoginScreenBinding
import com.test.bankdemoapp.domain.model.LoginUser
import com.test.bankdemoapp.presentation.dashboard.DashBoardActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginScreenBinding
    val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
           /* statusBarStyle = SystemBarStyle.dark(
                ContextCompat.getColor(this, R.color.blue)
            )*/
        )
        binding = ActivityLoginScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets()
        setupListeners()
        observeLoginState()
        observeEvents()
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.login) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {

            binding.tilUsername.error = null
            binding.tilPassword.error = null

            val username = binding.etUsername.text?.toString().orEmpty()
            val password = binding.etPassword.text?.toString().orEmpty()
            loginViewModel.login(username, password)
        }
    }

    private fun observeLoginState() {

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                loginViewModel.uiState.collect { state ->

                    val loginStr = getString(com.test.bankdemoapp.R.string.login)

                    // Loading
                    binding.btnLogin.text =
                        if (state.isLoading) "Logging in..."
                        else loginStr

                    // Disable button during API request
                    binding.btnLogin.isEnabled = !state.isLoading

                    // Error
                    binding.tilUsername.error = state.usernameError

                    binding.tilPassword.error = state.passwordError ?: state.errorMessage

                }
            }
        }

    }

    private fun observeEvents() {

        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                loginViewModel.events.collect { event ->

                    when (event) {

                        LoginUiEvent.NavigateToDashboard -> {

                           navigateToHome()
                        }
                    }
                }
            }
        }
    }

    private fun navigateToHome() {

        val user = loginViewModel.uiState.value.user

        user?.let {
            val intent = Intent(this, DashBoardActivity::class.java).apply {
                putExtra("customer_id", user.userid.toInt())
            }
            startActivity(intent)
            finish()
        }
    }
}