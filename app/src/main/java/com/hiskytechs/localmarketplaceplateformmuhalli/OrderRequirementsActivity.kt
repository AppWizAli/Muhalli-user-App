package com.hiskytechs.localmarketplaceplateformmuhalli.ui.checkout

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityOrderRequirementsBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.RetailerDashboardActivity

class OrderRequirementsActivity : BaseActivity() {

    private lateinit var binding: ActivityOrderRequirementsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderRequirementsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootOrderRequirements)
        setupToolbar(binding.toolbar)

        binding.addProductsButton.setOnClickListener {
            launch(RetailerDashboardActivity::class.java, finishCurrent = true)
        }
        binding.modifyCartButton.setOnClickListener { finish() }
    }
}
