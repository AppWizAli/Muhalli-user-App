package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.core.extensions.asUsdCurrency
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.OrderUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.TagTone
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.FragmentOrdersBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemOrderCardBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.orders.TrackOrderActivity

class OrdersFragment : BaseFragment() {

    private var _binding: FragmentOrdersBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrdersViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        applyBottomInsets(binding.rootOrders)
        binding.allOrdersButton.isChecked = true
        renderOrders(viewModel.orders)

        binding.allOrdersButton.setOnClickListener { renderOrders(viewModel.orders) }
        binding.processingOrdersButton.setOnClickListener { renderOrders(viewModel.orders.filter { it.status == "Processing" || it.status == "In Transit" }) }
        binding.deliveredOrdersButton.setOnClickListener { renderOrders(viewModel.orders.filter { it.status == "Delivered" }) }
    }

    private fun renderOrders(items: List<OrderUiModel>) {
        binding.ordersContainer.removeAllViews()
        items.forEach { order ->
            val itemBinding = ItemOrderCardBinding.inflate(layoutInflater, binding.ordersContainer, false)
            itemBinding.orderNumber.text = order.orderNumber
            itemBinding.orderDate.text = order.date
            itemBinding.orderSupplier.text = "${order.supplierName} • ${order.itemsCount} products"
            itemBinding.orderTotal.text = order.total.asUsdCurrency()
            itemBinding.orderStatus.text = order.status
            if (order.eta != null) {
                itemBinding.orderEta.visibility = View.VISIBLE
                itemBinding.orderEta.text = getString(R.string.orders_estimated_delivery, order.eta)
            }
            val colors = when (order.tagTone) {
                TagTone.Success -> R.color.accent_green
                TagTone.Warning -> R.color.accent_warning
                TagTone.Error -> R.color.accent_error
                TagTone.Info -> R.color.primary
                TagTone.Neutral -> R.color.text_secondary
            }
            itemBinding.orderStatus.setTextColor(ContextCompat.getColor(requireContext(), colors))
            itemBinding.viewDetailsButton.setOnClickListener {
                startActivity(android.content.Intent(requireContext(), TrackOrderActivity::class.java))
            }
            binding.ordersContainer.addView(itemBinding.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class OrdersViewModel : ViewModel() {
    val orders: List<OrderUiModel> = MockMarketplaceRepository.orders()
}
