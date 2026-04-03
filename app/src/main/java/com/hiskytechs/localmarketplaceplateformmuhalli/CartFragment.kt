package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.core.extensions.asUsdCurrency
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.CartSupplierGroupUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.FragmentCartBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemCartGroupBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemCartProductBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.checkout.CheckoutActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.checkout.OrderRequirementsActivity

class CartFragment : BaseFragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CartViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        applyBottomInsets(binding.rootCart)
        renderCart(viewModel.cartGroups)

        binding.itemsCountChip.text = getString(R.string.cart_items_count, viewModel.totalItems)
        binding.subtotalText.text = getString(R.string.cart_subtotal) + ": " + viewModel.subtotal.asUsdCurrency()
        binding.shippingText.text = getString(R.string.cart_shipping) + ": " + viewModel.shipping.asUsdCurrency()
        binding.totalText.text = getString(R.string.cart_total) + ": " + viewModel.total.asUsdCurrency()

        binding.proceedCheckoutButton.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), CheckoutActivity::class.java))
        }

        binding.root.findViewById<View>(R.id.rootCart)?.setOnClickListener(null)
    }

    private fun renderCart(groups: List<CartSupplierGroupUiModel>) {
        binding.cartGroupContainer.removeAllViews()
        groups.forEach { group ->
            val groupBinding = ItemCartGroupBinding.inflate(layoutInflater, binding.cartGroupContainer, false)
            groupBinding.groupName.text = group.supplierName
            groupBinding.groupDelivery.text = group.deliveryWindow
            groupBinding.groupTotal.text = group.items.sumOf { it.price * it.quantity }.asUsdCurrency()
            groupBinding.root.setOnClickListener {
                startActivity(android.content.Intent(requireContext(), OrderRequirementsActivity::class.java))
            }

            group.items.forEach { item ->
                val itemBinding = ItemCartProductBinding.inflate(layoutInflater, groupBinding.cartItemsContainer, false)
                itemBinding.productInitials.text = item.initials
                itemBinding.productName.text = item.name
                itemBinding.productPrice.text = item.price.asUsdCurrency()
                itemBinding.productQuantity.text = getString(R.string.cart_quantity, item.quantity)
                groupBinding.cartItemsContainer.addView(itemBinding.root)
            }

            binding.cartGroupContainer.addView(groupBinding.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class CartViewModel : ViewModel() {
    val cartGroups = MockMarketplaceRepository.cartGroups()
    val subtotal: Double = cartGroups.flatMap { it.items }.sumOf { it.price * it.quantity }
    val shipping: Double = 35.0
    val total: Double = subtotal + shipping
    val totalItems: Int = cartGroups.flatMap { it.items }.sumOf { it.quantity }
}
