package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import android.os.Bundle
import androidx.activity.viewModels
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySignInBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.RetailerDashboardActivity

class SignInActivity : BaseActivity() {

    private lateinit var binding: ActivitySignInBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSignIn)

        binding.loginButton.setOnClickListener {
            launch(RetailerDashboardActivity::class.java, finishCurrent = true)
        }

        binding.registerNowText.setOnClickListener {
            launch(SignUpActivity::class.java)
        }

        binding.forgotPasswordText.setOnClickListener {
            launch(ForgotPasswordActivity::class.java)
        }
    }
}
