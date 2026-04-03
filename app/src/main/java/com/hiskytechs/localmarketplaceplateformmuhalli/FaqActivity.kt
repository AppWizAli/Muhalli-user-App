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
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityFaqBinding

class FaqActivity : BaseActivity() {

    private lateinit var binding: ActivityFaqBinding
    private val viewModel: FaqViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFaqBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootFaq)
        setupToolbar(binding.toolbar)

        viewModel.sections.forEach { section ->
            binding.faqContainer.addView(TextView(this).apply {
                text = section.title
                textSize = 22f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            })
            section.items.forEach { item ->
                val card = MaterialCardView(this).apply {
                    setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                    radius = resources.getDimension(R.dimen.radius_medium)
                    strokeWidth = 1
                    strokeColor = ContextCompat.getColor(context, R.color.stroke)
                    layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                        topMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                    }
                }
                val container = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(32, 28, 32, 28)
                }
                container.addView(TextView(this).apply {
                    text = item.question
                    setTypeface(typeface, android.graphics.Typeface.BOLD)
                    setTextColor(ContextCompat.getColor(context, R.color.text_primary))
                })
                container.addView(TextView(this).apply {
                    text = item.answer
                    setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
                })
                card.addView(container)
                binding.faqContainer.addView(card)
            }
        }
    }
}

class FaqViewModel : ViewModel() {
    val sections = MockMarketplaceRepository.faqSections()
}
