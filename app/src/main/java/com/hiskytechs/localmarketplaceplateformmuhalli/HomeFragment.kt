package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.home

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.core.extensions.asUsdCurrency
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.SupplierUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.FragmentHomeBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemSupplierCardBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.chat.SupplierChatActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.notifications.NotificationsActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.search.SearchActivity

class HomeFragment : BaseFragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        applyBottomInsets(binding.rootHome)
        renderSuppliers(viewModel.suppliers)

        binding.notificationsButton.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), NotificationsActivity::class.java))
        }

        binding.searchBar.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), SearchActivity::class.java))
        }
    }

    private fun renderSuppliers(items: List<SupplierUiModel>) {
        binding.supplierContainer.removeAllViews()
        items.forEach { supplier ->
            val itemBinding = ItemSupplierCardBinding.inflate(layoutInflater, binding.supplierContainer, false)
            itemBinding.supplierInitials.text = supplier.initials
            itemBinding.supplierName.text = supplier.name
            itemBinding.supplierProductsCount.text = getString(R.string.categories_product_count, supplier.productsCount)
            itemBinding.deliveryWindow.text = supplier.deliveryWindow
            itemBinding.minimumAmount.text = supplier.minimumAmount.asUsdCurrency()
            itemBinding.minimumQuantity.text = "${supplier.minimumQuantity} min qty"

            val initialsBackground = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = resources.getDimension(R.dimen.radius_small)
                setColor(ContextCompat.getColor(requireContext(), supplier.accentColorRes))
            }
            itemBinding.supplierInitials.background = initialsBackground

            itemBinding.tagContainer.removeAllViews()
            supplier.tags.forEach { tag ->
                val textView = TextView(requireContext()).apply {
                    text = tag
                    setTextColor(ContextCompat.getColor(context, R.color.primary))
                    setPadding(24, 12, 24, 12)
                    background = ContextCompat.getDrawable(context, R.drawable.bg_chip_selected)
                    textSize = 12f
                }
                val params = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                params.marginEnd = resources.getDimensionPixelSize(R.dimen.space_8)
                itemBinding.tagContainer.addView(textView, params)
            }

            itemBinding.root.setOnClickListener {
                startActivity(android.content.Intent(requireContext(), SupplierChatActivity::class.java))
            }
            binding.supplierContainer.addView(itemBinding.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class HomeViewModel : ViewModel() {
    val suppliers: List<SupplierUiModel> = MockMarketplaceRepository.trustedSuppliers()
}
