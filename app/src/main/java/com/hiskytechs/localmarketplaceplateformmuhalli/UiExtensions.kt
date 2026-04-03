package com.hiskytechs.localmarketplaceplateformmuhalli.core.extensions

import android.content.Context
import android.widget.Toast
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

fun Context.showToast(message: CharSequence) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

fun Double.asUsdCurrency(): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.getDefault()).apply {
        currency = Currency.getInstance("USD")
        maximumFractionDigits = 2
        minimumFractionDigits = 2
    }
    return formatter.format(this)
}
