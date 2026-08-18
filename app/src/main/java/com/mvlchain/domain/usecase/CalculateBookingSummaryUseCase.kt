package com.mvlchain.domain.usecase

import com.mvlchain.domain.model.BookingItem
import com.mvlchain.domain.model.BookingSummary
import javax.inject.Inject

class CalculateBookingSummaryUseCase @Inject constructor() {

    operator fun invoke(list: List<BookingItem>): BookingSummary {
        val totalPrice = list.sumOf { it.price }

        return BookingSummary(
            totalCount = list.size, totalPrice = totalPrice
        )
    }
}