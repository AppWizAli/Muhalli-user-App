package com.hiskytechs.localmarketplaceplateformmuhalli.ui.search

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
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySortOptionsBinding

class SortOptionsActivity : BaseActivity() {

    private lateinit var binding: ActivitySortOptionsBinding
    private val viewModel: SortOptionsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySortOptionsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSort, applyBottom = false)
        setupToolbar(binding.toolbar)

        renderOptions()
        binding.cancelSortButton.setOnClickListener { finish() }
        binding.applySortButton.setOnClickListener { finish() }
    }

    private fun renderOptions() {
        viewModel.options.forEachIndexed { index, option ->
            val card = MaterialCardView(this).apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                radius = resources.getDimension(R.dimen.radius_medium)
                strokeWidth = if (index == 3) 2 else 1
                strokeColor = ContextCompat.getColor(context, if (index == 3) R.color.primary else R.color.stroke)
                layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                }
            }
            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 28, 32, 28)
            }
            val titleView = TextView(this).apply {
                text = option.first
                textSize = 20f
                setTextColor(ContextCompat.getColor(context, if (index == 3) R.color.primary else R.color.text_primary))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
            val subtitleView = TextView(this).apply {
                text = option.second
                textSize = 14f
                setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            }
            container.addView(titleView)
            container.addView(subtitleView)
            card.addView(container)
            binding.sortOptionContainer.addView(card)
        }
    }
}

class SortOptionsViewModel : ViewModel() {
    val options = listOf(
        "Fastest Delivery" to "Sort by delivery time",
        "Price: Low to High" to "Lowest prices first",
        "Price: High to Low" to "Highest prices first",
        "Most Popular" to "Based on orders",
        "Minimum Order Amount" to "Lowest minimum order",
        "Minimum Order Quantity" to "Lowest minimum quantity",
    )
}
