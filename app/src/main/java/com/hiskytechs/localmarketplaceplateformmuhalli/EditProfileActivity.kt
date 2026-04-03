package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityEditProfileBinding

class EditProfileActivity : BaseActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootEditProfile)
        setupToolbar(binding.toolbar)

        binding.saveChangesButton.setOnClickListener { finish() }
    }
}
