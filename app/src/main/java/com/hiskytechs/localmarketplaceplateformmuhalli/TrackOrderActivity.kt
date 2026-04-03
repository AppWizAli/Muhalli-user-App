package com.hiskytechs.localmarketplaceplateformmuhalli.ui.orders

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
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityTrackOrderBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.chat.SupplierChatActivity

class TrackOrderActivity : BaseActivity() {

    private lateinit var binding: ActivityTrackOrderBinding
    private val viewModel: TrackOrderViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTrackOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootTrackOrder)
        setupToolbar(binding.toolbar)

        binding.trackOrderSummaryText.text = "Al-Hamd Wholesale\nOrder #WM-2024-03-16-7823\nEstimated Delivery: March 18-19, 2024"
        binding.trackAddressText.text = "Delivery Address:\n123 Commerce Street, Industrial Area, Dubai"
        renderSteps()

        binding.contactSupplierButton.setOnClickListener {
            launch(SupplierChatActivity::class.java)
        }
        binding.viewAllOrdersButton.setOnClickListener { finish() }
    }

    private fun renderSteps() {
        viewModel.steps.forEach { step ->
            val card = MaterialCardView(this).apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                radius = resources.getDimension(R.dimen.radius_medium)
                strokeWidth = 1
                strokeColor = ContextCompat.getColor(context, R.color.stroke)
                layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                }
            }
            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 28, 32, 28)
            }
            container.addView(TextView(this).apply {
                text = step.title
                textSize = 18f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setTextColor(ContextCompat.getColor(context, if (step.complete) R.color.accent_green else R.color.text_primary))
            })
            container.addView(TextView(this).apply {
                text = step.subtitle
                setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            })
            container.addView(TextView(this).apply {
                text = step.timestamp
                setTextColor(ContextCompat.getColor(context, R.color.primary))
            })
            card.addView(container)
            binding.trackStepsContainer.addView(card)
        }
    }
}

class TrackOrderViewModel : ViewModel() {
    val steps = MockMarketplaceRepository.deliverySteps()
}
