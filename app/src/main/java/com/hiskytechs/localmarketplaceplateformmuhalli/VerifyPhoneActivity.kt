package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import android.os.Bundle
import androidx.activity.viewModels
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityVerifyPhoneBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.RetailerDashboardActivity

class VerifyPhoneActivity : BaseActivity() {

    private lateinit var binding: ActivityVerifyPhoneBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyPhoneBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootVerifyPhone)

        binding.verifyPhoneSubtitle.text = getString(
            R.string.auth_verify_phone_subtitle,
            viewModel.verificationPhone.value.orEmpty(),
        )

        binding.verifyButton.setOnClickListener {
            launch(RetailerDashboardActivity::class.java, finishCurrent = true)
        }
    }
}
