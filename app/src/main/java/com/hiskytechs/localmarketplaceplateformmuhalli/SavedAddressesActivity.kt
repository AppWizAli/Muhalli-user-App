package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.google.android.material.card.MaterialCardView
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySavedAddressesBinding

class SavedAddressesActivity : BaseActivity() {

    private lateinit var binding: ActivitySavedAddressesBinding
    private val viewModel: SavedAddressesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedAddressesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSavedAddresses, applyBottom = false)
        setupToolbar(binding.toolbar)

        renderAddresses()
        binding.addAddressButton.setOnClickListener { launch(AddEditAddressActivity::class.java) }
    }

    private fun renderAddresses() {
        viewModel.addresses.forEach { address ->
            val card = MaterialCardView(this).apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                radius = resources.getDimension(R.dimen.radius_medium)
                strokeWidth = if (address.isDefault) 2 else 1
                strokeColor = ContextCompat.getColor(context, if (address.isDefault) R.color.primary else R.color.stroke)
                layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                }
            }
            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 28, 32, 28)
            }
            container.addView(TextView(this).apply {
                text = address.label
                textSize = 18f
                setTextColor(ContextCompat.getColor(context, R.color.text_primary))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })
            container.addView(TextView(this).apply {
                text = "${address.lineOne}\n${address.city}\n${address.phone}"
                setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            })
            card.addView(container)
            binding.addressContainer.addView(card)
        }
    }
}

class SavedAddressesViewModel : ViewModel() {
    val addresses = MockMarketplaceRepository.addresses()
}
