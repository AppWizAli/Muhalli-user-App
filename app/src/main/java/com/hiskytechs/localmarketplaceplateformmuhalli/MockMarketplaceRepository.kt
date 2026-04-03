package com.hiskytechs.localmarketplaceplateformmuhalli.data.repository

import android.R
import com.hiskytechs.localmarketplaceplateformmuhalli.R as AppR
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.AddressUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.CartProductUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.CartSupplierGroupUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.CategoryUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.ChatMessageUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.DeliveryStepUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.FaqItemUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.FaqSectionUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.MessageSide
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.NotificationUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.OnboardingPageUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.OrderUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.ProfileStatUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.SearchSuggestionUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.SupplierUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.SupportOptionUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.TagTone

object MockMarketplaceRepository {

    fun onboardingPages(): List<OnboardingPageUiModel> = listOf(
        OnboardingPageUiModel(
            titleRes = AppR.string.onboarding_title_suppliers,
            descriptionRes = AppR.string.onboarding_desc_suppliers,
            iconRes = R.drawable.ic_menu_myplaces,
        ),
        OnboardingPageUiModel(
            titleRes = AppR.string.onboarding_title_bulk,
            descriptionRes = AppR.string.onboarding_desc_bulk,
            iconRes = R.drawable.ic_menu_add,
        ),
        OnboardingPageUiModel(
            titleRes = AppR.string.onboarding_title_delivery,
            descriptionRes = AppR.string.onboarding_desc_delivery,
            iconRes = R.drawable.ic_menu_send,
        ),
    )

    fun trustedSuppliers(): List<SupplierUiModel> = listOf(
        SupplierUiModel("Al-Hamd Wholesale", 250, listOf("Snacks", "Beverages"), "1-2 days", 500.0, 20, AppR.color.surface_soft_blue, "AH"),
        SupplierUiModel("Al-Sadiqa Company", 180, listOf("Groceries", "Dairy"), "Same day", 300.0, 15, AppR.color.surface_soft_green, "AS"),
        SupplierUiModel("Al-Far Imports", 320, listOf("Import Items", "Bulk Goods"), "2-3 days", 1000.0, 50, AppR.color.surface_soft_yellow, "AF"),
        SupplierUiModel("Premium Foods LLC", 210, listOf("Premium Snacks", "Confectionery"), "1-2 days", 400.0, 25, AppR.color.surface_soft_pink, "PF"),
        SupplierUiModel("Global Trade Supplies", 290, listOf("International Brands", "Drinks"), "Same day", 600.0, 30, AppR.color.surface_soft_purple, "GT"),
    )

    fun categories(): List<CategoryUiModel> = listOf(
        CategoryUiModel("Snacks", 245, AppR.color.surface_soft_yellow, "S"),
        CategoryUiModel("Chips", 189, AppR.color.surface_soft_blue, "C"),
        CategoryUiModel("Mineral Water", 156, AppR.color.surface_soft_green, "W"),
        CategoryUiModel("Groceries", 567, AppR.color.surface_soft_pink, "G"),
        CategoryUiModel("Drinks", 234, AppR.color.surface_soft_purple, "D"),
        CategoryUiModel("Fresh Fruits", 145, AppR.color.accent_error_soft, "F"),
        CategoryUiModel("Meat", 98, AppR.color.surface_soft_yellow, "M"),
        CategoryUiModel("Coffee & Tea", 123, AppR.color.surface_soft_purple, "T"),
        CategoryUiModel("Frozen Foods", 187, AppR.color.surface_soft_green, "F"),
        CategoryUiModel("Bakery", 156, AppR.color.surface_soft_yellow, "B"),
        CategoryUiModel("Seafood", 87, AppR.color.surface_soft_blue, "S"),
        CategoryUiModel("Dairy", 203, AppR.color.accent_info_soft, "D"),
    )

    fun recentSearches(): List<String> = listOf(
        "Potato chips",
        "Energy drinks",
        "Mineral water",
        "Chocolate cookies",
    )

    fun trendingProducts(): List<SearchSuggestionUiModel> = listOf(
        SearchSuggestionUiModel("Premium Snack Mix", "Snacks"),
        SearchSuggestionUiModel("Soft Drinks 24 Pack", "Beverages"),
        SearchSuggestionUiModel("Organic Coffee Beans", "Coffee"),
        SearchSuggestionUiModel("Protein Bars", "Snacks"),
        SearchSuggestionUiModel("Green Tea Collection", "Tea"),
    )

    fun cartGroups(): List<CartSupplierGroupUiModel> = listOf(
        CartSupplierGroupUiModel(
            supplierName = "Al-Hamd Wholesale",
            deliveryWindow = "2-3 business days",
            items = listOf(
                CartProductUiModel("Premium Potato Chips", "Al-Hamd Wholesale", 45.99, 2, "PC"),
                CartProductUiModel("Energy Drinks 24 Pack", "Al-Hamd Wholesale", 120.00, 1, "ED"),
            ),
        ),
        CartSupplierGroupUiModel(
            supplierName = "Al-Sadiqa Company",
            deliveryWindow = "1-2 business days",
            items = listOf(
                CartProductUiModel("Mixed Nuts Deluxe", "Al-Sadiqa Company", 89.99, 3, "MN"),
                CartProductUiModel("Organic Coffee Beans", "Al-Sadiqa Company", 156.00, 2, "OC"),
            ),
        ),
    )

    fun orders(): List<OrderUiModel> = listOf(
        OrderUiModel("ORD-12345", "Al-Hamd Wholesale", "March 14, 2026", 3, 231.97, "Delivered", tagTone = TagTone.Success),
        OrderUiModel("ORD-12344", "Al-Sadiqa Company", "March 12, 2026", 2, 269.98, "In Transit", eta = "March 17, 2026", tagTone = TagTone.Info),
        OrderUiModel("ORD-12343", "Al-Far Imports", "March 10, 2026", 5, 445.50, "Processing", tagTone = TagTone.Warning),
        OrderUiModel("ORD-12342", "Premium Foods LLC", "March 8, 2026", 4, 389.99, "Delivered", tagTone = TagTone.Success),
        OrderUiModel("ORD-12341", "Global Trade Supplies", "March 5, 2026", 2, 178.00, "Cancelled", tagTone = TagTone.Error),
    )

    fun currentOrders(): List<OrderUiModel> = listOf(
        OrderUiModel("#WM-2024-03-16-7823", "Al-Hamd Wholesale", "March 16, 2024", 3, 211.98, "Preparing", tagTone = TagTone.Warning),
        OrderUiModel("#WM-2024-03-15-6712", "Al-Sadiqa Company", "March 15, 2024", 4, 584.99, "Out for Delivery", tagTone = TagTone.Info),
    )

    fun notifications(): List<NotificationUiModel> = listOf(
        NotificationUiModel("Order Delivered", "Your order #WM-2024-03-12-5601 from Al-Hamd has been delivered.", "2 hours ago", true, TagTone.Info),
        NotificationUiModel("New Message from Al-Hamd Wholesale", "We have a special offer for you on bulk orders. Check it out!", "5 hours ago", true, TagTone.Success),
        NotificationUiModel("Order Out for Delivery", "Your order #WM-2024-03-15-6712 is on the way.", "1 day ago", false, TagTone.Warning),
        NotificationUiModel("Flash Sale Alert!", "Get 20% off on all snacks this weekend only.", "2 days ago", false, TagTone.Error),
        NotificationUiModel("Order Confirmed", "Your order #WM-2024-03-16-7823 has been confirmed by Al-Hamd.", "3 days ago", false, TagTone.Info),
        NotificationUiModel("New Message from Al-Sadiqa Company", "Thank you for your order. We're preparing it for dispatch.", "4 days ago", false, TagTone.Success),
        NotificationUiModel("New Products Available", "Check out our new range of organic products from local farms.", "5 days ago", false, TagTone.Error),
    )

    fun chatMessages(): List<ChatMessageUiModel> = listOf(
        ChatMessageUiModel("Hello! Thank you for your order. How can I help you today?", "10:32 AM", MessageSide.Incoming),
        ChatMessageUiModel("Hi! I wanted to ask about the delivery time for my recent order.", "10:34 AM", MessageSide.Outgoing),
        ChatMessageUiModel("Your order #WM-2024-03-16-7823 will be delivered on March 18-19, 2024.", "10:34 AM", MessageSide.Incoming),
        ChatMessageUiModel("Great! Can I add more items to this order?", "10:35 AM", MessageSide.Outgoing),
        ChatMessageUiModel("Unfortunately, once an order is confirmed, we cannot add items. However, you can place a new order and we'll try to combine the delivery.", "10:36 AM", MessageSide.Incoming),
        ChatMessageUiModel("That sounds perfect. Thank you.", "10:38 AM", MessageSide.Outgoing),
    )

    fun profileStats(): List<ProfileStatUiModel> = listOf(
        ProfileStatUiModel("24", "Orders"),
        ProfileStatUiModel("8", "Suppliers"),
        ProfileStatUiModel("$2.4K", "Total Spend"),
    )

    fun addresses(): List<AddressUiModel> = listOf(
        AddressUiModel("Business Address", "123 Commerce Street, Industrial Area", "Dubai", "+971 50 123 4567", true),
        AddressUiModel("Warehouse", "45 Storage Road, Al Quoz", "Dubai", "+971 50 987 6543"),
        AddressUiModel("Home Office", "78 Residential Street, Jumeirah", "Dubai", "+971 50 555 1234"),
    )

    fun supportOptions(): List<SupportOptionUiModel> = listOf(
        SupportOptionUiModel("FAQ", "Find answers to common questions", tone = TagTone.Info),
        SupportOptionUiModel("Live Chat", "Chat with our support team", tone = TagTone.Success),
        SupportOptionUiModel("Email Support", "Reach us anytime", "support@wholesalemarket.com", TagTone.Error),
        SupportOptionUiModel("Phone Support", "Call during business hours", "+971 4 123 4567", TagTone.Warning),
        SupportOptionUiModel("Help Center", "Browse our help articles", tone = TagTone.Info),
    )

    fun faqSections(): List<FaqSectionUiModel> = listOf(
        FaqSectionUiModel(
            "Orders",
            listOf(
                FaqItemUiModel("How do I place an order?", "Browse suppliers, add products to your cart, and continue to checkout to place your order."),
                FaqItemUiModel("What is the minimum order quantity?", "Each supplier sets their own minimum amount and minimum quantity requirements."),
                FaqItemUiModel("Can I modify my order after placing it?", "Confirmed orders cannot be edited, but you can contact the supplier to check next steps."),
            ),
        ),
        FaqSectionUiModel(
            "Delivery",
            listOf(
                FaqItemUiModel("How long does delivery take?", "Delivery time varies by supplier and is shown on supplier cards, checkout, and order tracking."),
                FaqItemUiModel("Do you deliver to all areas?", "Delivery coverage depends on the supplier and your selected delivery address."),
                FaqItemUiModel("How can I track my order?", "Open Orders and select View Details to see delivery progress in real time."),
            ),
        ),
        FaqSectionUiModel(
            "Suppliers",
            listOf(
                FaqItemUiModel("How do I contact a supplier?", "You can use the in-app chat from order and supplier screens."),
                FaqItemUiModel("Are all suppliers verified?", "Verified suppliers are marked in the app and reviewed by our marketplace team."),
                FaqItemUiModel("Can I return products?", "Return policies vary by supplier. Contact support for guidance on a specific order."),
            ),
        ),
        FaqSectionUiModel(
            "Account & Payment",
            listOf(
                FaqItemUiModel("What payment methods do you accept?", "Cash on delivery is available in this demo. Card and wallet support can be added later."),
                FaqItemUiModel("Is my payment information secure?", "Yes, payment and account data should always be handled through secure encrypted channels."),
                FaqItemUiModel("How do I update my business information?", "Open Profile, then Edit Profile or Business Details to update your information."),
            ),
        ),
    )

    fun deliverySteps(): List<DeliveryStepUiModel> = listOf(
        DeliveryStepUiModel("Order Placed", "Your order has been confirmed", "March 16, 2024 - 10:30 AM", true),
        DeliveryStepUiModel("Order Confirmed", "Supplier confirmed your order", "March 16, 2024 - 11:15 AM", true),
        DeliveryStepUiModel("Preparing Order", "Your items are being prepared", "March 16, 2024 - 2:45 PM", true),
        DeliveryStepUiModel("Out for Delivery", "Order is on the way", "Estimated: March 18, 2024", false),
        DeliveryStepUiModel("Delivered", "Order delivered successfully", "Estimated: March 18, 2024", false),
    )
}
