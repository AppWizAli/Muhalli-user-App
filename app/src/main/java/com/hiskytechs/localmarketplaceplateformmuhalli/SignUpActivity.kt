package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import android.os.Bundle
import androidx.activity.viewModels
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySignUpBinding

class SignUpActivity : BaseActivity() {

    private lateinit var binding: ActivitySignUpBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSignUp)

        binding.createAccountButton.setOnClickListener {
            launch(VerifyPhoneActivity::class.java)
        }

        binding.signInText.setOnClickListener {
            finish()
        }
    }
}
