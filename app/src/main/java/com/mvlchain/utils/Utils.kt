package com.mvlchain.utils

import java.text.NumberFormat
import java.util.Locale

fun formatPrice(amount: Double): String {
    val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
    return format.format(amount)
}