package com.hiskytechs.localmarketplaceplateformmuhalli.ui.checkout

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityOrderPlacedBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.RetailerDashboardActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.orders.TrackOrderActivity

class OrderPlacedActivity : BaseActivity() {

    private lateinit var binding: ActivityOrderPlacedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderPlacedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootOrderPlaced)

        binding.orderPlacedSummaryText.text = "Order Number: #WM-2024-03-16-7823\nOrder Date: March 16, 2024\nTotal Amount Paid: $796.97"
        binding.deliveryInfoText.text = "Al-Hamd Wholesale\nEstimated Delivery: March 18-19, 2024\n\nAl-Sadiqa Company\nEstimated Delivery: March 17-18, 2024"

        binding.trackOrderButton.setOnClickListener {
            launch(TrackOrderActivity::class.java)
        }
        binding.continueShoppingButton.setOnClickListener {
            launch(RetailerDashboardActivity::class.java, finishCurrent = true)
        }
    }
}
