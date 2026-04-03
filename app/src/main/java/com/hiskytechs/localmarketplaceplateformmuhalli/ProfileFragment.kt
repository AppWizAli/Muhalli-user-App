package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.ProfileStatUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.FragmentProfileBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemMenuRowBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemProfileStatBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.notifications.NotificationsActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.AboutAppActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.EditProfileActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.HelpSupportActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.RetailProfileActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.SavedAddressesActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile.SettingsActivity

class ProfileFragment : BaseFragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        applyBottomInsets(binding.rootProfile)
        renderStats(viewModel.stats)
        renderMenu()
    }

    private fun renderStats(items: List<ProfileStatUiModel>) {
        binding.statsContainer.removeAllViews()
        items.forEachIndexed { index, item ->
            val statBinding = ItemProfileStatBinding.inflate(layoutInflater, binding.statsContainer, false)
            statBinding.statValue.text = item.value
            statBinding.statLabel.text = item.label
            if (index == items.lastIndex) {
                statBinding.root.layoutParams = (statBinding.root.layoutParams as ViewGroup.MarginLayoutParams).apply {
                    marginEnd = 0
                }
            }
            binding.statsContainer.addView(statBinding.root)
        }
    }

    private fun renderMenu() {
        binding.profileMenuContainer.removeAllViews()
        val menuItems = listOf(
            Triple("EP", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_edit_profile), EditProfileActivity::class.java),
            Triple("BP", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_business_details), RetailProfileActivity::class.java),
            Triple("AD", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_delivery_addresses), SavedAddressesActivity::class.java),
            Triple("NT", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_notifications), NotificationsActivity::class.java),
            Triple("ST", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_settings), SettingsActivity::class.java),
            Triple("HS", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_help_support), HelpSupportActivity::class.java),
            Triple("AB", getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.profile_about_app), AboutAppActivity::class.java),
        )
        menuItems.forEach { (icon, title, destination) ->
            val menuBinding = ItemMenuRowBinding.inflate(layoutInflater, binding.profileMenuContainer, false)
            menuBinding.menuIcon.text = icon
            menuBinding.menuTitle.text = title
            menuBinding.menuSubtitle.text = getString(com.hiskytechs.localmarketplaceplateformmuhalli.R.string.placeholder_coming_soon)
            menuBinding.root.setOnClickListener {
                startActivity(android.content.Intent(requireContext(), destination))
            }
            binding.profileMenuContainer.addView(menuBinding.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class ProfileViewModel : ViewModel() {
    val stats = MockMarketplaceRepository.profileStats()
}
