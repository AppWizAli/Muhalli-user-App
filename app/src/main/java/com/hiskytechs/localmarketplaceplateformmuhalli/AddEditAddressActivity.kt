package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityAddEditAddressBinding

class AddEditAddressActivity : BaseActivity() {

    private lateinit var binding: ActivityAddEditAddressBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootAddAddress)
        setupToolbar(binding.toolbar)

        binding.saveAddressButton.setOnClickListener { finish() }
    }
}
