package com.hiskytechs.localmarketplaceplateformmuhalli.ui.search

import android.graphics.drawable.GradientDrawable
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
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySearchBinding

class SearchActivity : BaseActivity() {

    private lateinit var binding: ActivitySearchBinding
    private val viewModel: SearchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSearch)

        binding.backButton.setOnClickListener { finish() }
        binding.clearRecentText.setOnClickListener { binding.recentContainer.removeAllViews() }

        renderRecent()
        renderTrending()
    }

    private fun renderRecent() {
        viewModel.recentSearches.forEach { query ->
            binding.recentContainer.addView(createRowCard(query, "Recent"))
        }
    }

    private fun renderTrending() {
        viewModel.trendingProducts.forEach { product ->
            binding.trendingContainer.addView(createRowCard(product.name, product.category))
        }
    }

    private fun createRowCard(title: String, subtitle: String): MaterialCardView {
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
        val titleView = TextView(this).apply {
            text = title
            setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            textSize = 18f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        val subtitleView = TextView(this).apply {
            text = subtitle
            setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            textSize = 14f
        }
        container.addView(titleView)
        container.addView(subtitleView)
        card.addView(container)
        return card
    }
}

class SearchViewModel : ViewModel() {
    val recentSearches = MockMarketplaceRepository.recentSearches()
    val trendingProducts = MockMarketplaceRepository.trendingProducts()
}
