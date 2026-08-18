package com.mvlchain.domain.model


data class BookingItem(
    val pointA: SelectedPointsData, val pointB: SelectedPointsData, val price: Double
)