package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityResetPasswordBinding

class ResetPasswordActivity : BaseActivity() {

    private lateinit var binding: ActivityResetPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResetPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootResetPassword)

        binding.resetPasswordButton.setOnClickListener {
            launch(SignInActivity::class.java, finishCurrent = true)
        }
    }
}
