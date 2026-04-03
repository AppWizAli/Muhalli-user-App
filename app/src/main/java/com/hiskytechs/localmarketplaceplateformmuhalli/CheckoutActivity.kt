package com.hiskytechs.localmarketplaceplateformmuhalli.ui.checkout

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
import com.hiskytechs.localmarketplaceplateformmuhalli.core.extensions.asUsdCurrency
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityCheckoutBinding

class CheckoutActivity : BaseActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private val viewModel: CheckoutViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootCheckout, applyBottom = false)
        setupToolbar(binding.toolbar)

        binding.addressLineText.text = "123 Commerce Street, Industrial Area, Dubai\n+971 50 123 4567"
        binding.checkoutTotalsText.text = "${getString(R.string.cart_total)}: ${viewModel.total.asUsdCurrency()}"
        renderOrderSummary()

        binding.placeOrderButton.setOnClickListener {
            launch(OrderPlacedActivity::class.java)
        }
    }

    private fun renderOrderSummary() {
        viewModel.groups.forEach { group ->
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
                text = "${group.supplierName} • ${group.deliveryWindow}"
                textSize = 18f
                setTextColor(ContextCompat.getColor(context, R.color.text_primary))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })
            group.items.forEach { item ->
                container.addView(TextView(this).apply {
                    text = "${item.name} x${item.quantity}  ${item.price.asUsdCurrency()}"
                    textSize = 14f
                    setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
                })
            }
            card.addView(container)
            binding.checkoutOrderContainer.addView(card)
        }
    }
}

class CheckoutViewModel : ViewModel() {
    val groups = MockMarketplaceRepository.cartGroups()
    val total: Double = groups.flatMap { it.items }.sumOf { it.price * it.quantity } + 35.0
}
