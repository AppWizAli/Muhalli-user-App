package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main

import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityRetailerDashboardBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.cart.CartFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.categories.CategoriesFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.home.HomeFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.orders.OrdersFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.profile.ProfileFragment

class RetailerDashboardActivity : BaseActivity() {

    private lateinit var binding: ActivityRetailerDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRetailerDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootDashboard, applyBottom = false)

        binding.navHome.setOnClickListener { switchTo(HomeFragment(), binding.navHome) }
        binding.navCategories.setOnClickListener { switchTo(CategoriesFragment(), binding.navCategories) }
        binding.navCart.setOnClickListener { switchTo(CartFragment(), binding.navCart) }
        binding.navOrders.setOnClickListener { switchTo(OrdersFragment(), binding.navOrders) }
        binding.navProfile.setOnClickListener { switchTo(ProfileFragment(), binding.navProfile) }

        if (savedInstanceState == null) {
            switchTo(HomeFragment(), binding.navHome)
        }
    }

    private fun switchTo(fragment: Fragment, selectedItem: TextView) {
        supportFragmentManager.beginTransaction()
            .replace(binding.dashboardContainer.id, fragment)
            .commit()

        listOf(
            binding.navHome,
            binding.navCategories,
            binding.navCart,
            binding.navOrders,
            binding.navProfile,
        ).forEach { item ->
            val colorRes = if (item == selectedItem) R.color.primary else R.color.text_secondary
            val tint = ContextCompat.getColorStateList(this, colorRes)
            item.setTextColor(ContextCompat.getColor(this, colorRes))
            item.compoundDrawableTintList = tint ?: ColorStateList.valueOf(ContextCompat.getColor(this, colorRes))
        }
    }
}
