package com.hiskytechs.localmarketplaceplateformmuhalli.ui.search

import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import com.google.android.material.chip.Chip
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityFiltersBinding

class FiltersActivity : BaseActivity() {

    private lateinit var binding: ActivityFiltersBinding
    private val viewModel: FiltersViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFiltersBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootFilters, applyBottom = false)
        setupToolbar(binding.toolbar)

        addChips(binding.categoryChipGroup, viewModel.categories)
        addChips(binding.supplierChipGroup, viewModel.suppliers)
        addChips(binding.deliveryChipGroup, viewModel.deliverySpeeds)

        binding.cancelButton.setOnClickListener { finish() }
        binding.applyFiltersButton.setOnClickListener { finish() }
    }

    private fun addChips(group: com.google.android.material.chip.ChipGroup, labels: List<String>) {
        labels.forEach { label ->
            val chip = Chip(this).apply {
                text = label
                isCheckable = true
                setTextAppearanceResource(com.google.android.material.R.style.TextAppearance_MaterialComponents_Body2)
            }
            group.addView(chip)
        }
    }
}

class FiltersViewModel : ViewModel() {
    val categories = listOf("Snacks", "Beverages", "Groceries", "Frozen Foods", "Bakery", "Dairy")
    val suppliers = listOf(
        "Verified",
        "Premium",
        "Local",
        "International",
    )
    val deliverySpeeds = listOf("Same Day", "1-2 Days", "2-3 Days", "3-5 Days")
}
