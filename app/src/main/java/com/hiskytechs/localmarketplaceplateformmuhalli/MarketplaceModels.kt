package com.hiskytechs.localmarketplaceplateformmuhalli.data.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class OnboardingPageUiModel(
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val iconRes: Int,
)

data class SupplierUiModel(
    val name: String,
    val productsCount: Int,
    val tags: List<String>,
    val deliveryWindow: String,
    val minimumAmount: Double,
    val minimumQuantity: Int,
    @ColorRes val accentColorRes: Int,
    val initials: String,
)

data class CategoryUiModel(
    val name: String,
    val productsCount: Int,
    @ColorRes val accentColorRes: Int,
    val initials: String,
)

data class SearchSuggestionUiModel(
    val name: String,
    val category: String,
)

data class CartProductUiModel(
    val name: String,
    val supplier: String,
    val price: Double,
    val quantity: Int,
    val initials: String,
)

data class CartSupplierGroupUiModel(
    val supplierName: String,
    val items: List<CartProductUiModel>,
    val deliveryWindow: String,
)

data class OrderUiModel(
    val orderNumber: String,
    val supplierName: String,
    val date: String,
    val itemsCount: Int,
    val total: Double,
    val status: String,
    val eta: String? = null,
    val tagTone: TagTone = TagTone.Info,
)

data class NotificationUiModel(
    val title: String,
    val message: String,
    val relativeTime: String,
    val unread: Boolean,
    val tone: TagTone,
)

enum class MessageSide {
    Incoming,
    Outgoing,
}

data class ChatMessageUiModel(
    val message: String,
    val time: String,
    val side: MessageSide,
)

data class ProfileStatUiModel(
    val value: String,
    val label: String,
)

data class AddressUiModel(
    val label: String,
    val lineOne: String,
    val city: String,
    val phone: String,
    val isDefault: Boolean = false,
)

data class SupportOptionUiModel(
    val title: String,
    val subtitle: String,
    val value: String? = null,
    val tone: TagTone,
)

data class FaqItemUiModel(
    val question: String,
    val answer: String,
)

data class FaqSectionUiModel(
    val title: String,
    val items: List<FaqItemUiModel>,
)

data class DeliveryStepUiModel(
    val title: String,
    val subtitle: String,
    val timestamp: String,
    val complete: Boolean,
)

enum class TagTone {
    Success,
    Warning,
    Error,
    Info,
    Neutral,
}
