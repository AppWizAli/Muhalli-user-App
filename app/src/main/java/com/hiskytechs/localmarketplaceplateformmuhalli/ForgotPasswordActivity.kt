package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityForgotPasswordBinding

class ForgotPasswordActivity : BaseActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootForgotPassword)
        setupToolbar(binding.toolbar)

        binding.sendResetLinkButton.setOnClickListener {
            launch(ResetPasswordActivity::class.java)
        }

        binding.signInText.setOnClickListener {
            finish()
        }
    }
}
