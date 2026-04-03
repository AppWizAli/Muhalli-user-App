package com.hiskytechs.localmarketplaceplateformmuhalli.ui.onboarding

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.OnboardingPageUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityOnboardingBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemOnboardingPageBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth.SignInActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class OnboardingActivity : BaseActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private val viewModel: OnboardingViewModel by viewModels()

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootOnboarding, applyBottom = false)

        val adapter = OnboardingPagerAdapter(viewModel.pages)
        binding.onboardingPager.adapter = adapter

        binding.onboardingPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                viewModel.setCurrentPage(position)
                renderPageState(position)
            }
        })

        binding.primaryActionButton.setOnClickListener {
            val currentPage = viewModel.currentPage.value ?: 0
            if (currentPage < adapter.itemCount - 1) {
                binding.onboardingPager.currentItem = currentPage + 1
            } else {
                launch(SignInActivity::class.java, finishCurrent = true)
            }
        }

        binding.secondaryActionText.setOnClickListener {
            launch(SignInActivity::class.java, finishCurrent = true)
        }

        renderPageState(0)
    }

    private fun renderPageState(pageIndex: Int) {
        val indicators = listOf(binding.indicatorOne, binding.indicatorTwo, binding.indicatorThree)
        indicators.forEachIndexed { index, indicator ->
            val isSelected = index == pageIndex
            indicator.setBackgroundResource(if (isSelected) R.drawable.bg_chip_selected else R.drawable.bg_card_surface)
            indicator.updateLayoutParams<ViewGroup.LayoutParams> {
                width = if (isSelected) resources.getDimensionPixelSize(R.dimen.space_28) else resources.getDimensionPixelSize(R.dimen.space_8)
            }
        }

        val isLastPage = pageIndex == indicators.lastIndex
        binding.primaryActionButton.text = getString(if (isLastPage) R.string.common_get_started else R.string.common_next)
        binding.secondaryActionText.text = getString(if (isLastPage) R.string.common_sign_in else R.string.common_skip)
    }
}

class OnboardingViewModel : ViewModel() {
    val pages: List<OnboardingPageUiModel> = MockMarketplaceRepository.onboardingPages()

    private val _currentPage = MutableLiveData(0)
    val currentPage: LiveData<Int> = _currentPage

    fun setCurrentPage(index: Int) {
        _currentPage.value = index
    }
}

private class OnboardingPagerAdapter(
    private val items: List<OnboardingPageUiModel>,
) : RecyclerView.Adapter<OnboardingPagerAdapter.OnboardingViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val binding = ItemOnboardingPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OnboardingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class OnboardingViewHolder(
        private val binding: ItemOnboardingPageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: OnboardingPageUiModel) {
            binding.onboardingIcon.setImageResource(item.iconRes)
            binding.onboardingTitle.setText(item.titleRes)
            binding.onboardingDescription.setText(item.descriptionRes)
        }
    }
}
