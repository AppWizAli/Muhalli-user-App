package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import androidx.core.content.ContextCompat
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityProfileOverviewBinding

class RetailProfileActivity : BaseActivity() {

    private lateinit var binding: ActivityProfileOverviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileOverviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootProfileOverview)

        binding.contactInfoText.text = "${getString(R.string.profile_phone)}\n+971 50 123 4567\n\n${getString(R.string.profile_email)}\nmystore@email.com"
        binding.editProfileButton.setOnClickListener { launch(EditProfileActivity::class.java) }
        binding.logoutButton.setOnClickListener { finish() }
    }
}
