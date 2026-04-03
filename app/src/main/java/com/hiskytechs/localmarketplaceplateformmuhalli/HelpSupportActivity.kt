package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityHelpSupportBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemMenuRowBinding

class HelpSupportActivity : BaseActivity() {

    private lateinit var binding: ActivityHelpSupportBinding
    private val viewModel: HelpSupportViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHelpSupportBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootHelpSupport)
        setupToolbar(binding.toolbar)

        viewModel.options.forEach { option ->
            val itemBinding = ItemMenuRowBinding.inflate(layoutInflater, binding.supportOptionContainer, false)
            itemBinding.menuIcon.text = option.title.take(2).uppercase()
            itemBinding.menuTitle.text = option.title
            itemBinding.menuSubtitle.text = option.value ?: option.subtitle
            itemBinding.root.setOnClickListener {
                if (option.title == "FAQ") launch(FaqActivity::class.java)
            }
            binding.supportOptionContainer.addView(itemBinding.root)
        }
    }
}

class HelpSupportViewModel : ViewModel() {
    val options = MockMarketplaceRepository.supportOptions()
}
