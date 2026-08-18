package com.mvlchain.presentation.booking.viewmodel

import androidx.lifecycle.ViewModel
import com.mvlchain.domain.model.BookingItem
import com.mvlchain.domain.model.BookingSummary
import com.mvlchain.domain.model.SelectedPointsData
import com.mvlchain.domain.usecase.CalculateBookingSummaryUseCase
import com.mvlchain.domain.usecase.GeneratePriceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val generatePriceUseCase: GeneratePriceUseCase,
    private val calculateBookingSummaryUseCase: CalculateBookingSummaryUseCase
) : ViewModel() {

    private val _price = MutableStateFlow(0.0)
    val price = _price.asStateFlow()

    private val _bookings = MutableStateFlow<List<BookingItem>>(emptyList())
    val bookings = _bookings.asStateFlow()

    private val _summary = MutableStateFlow(
        BookingSummary(0, 0.0)
    )
    val summary = _summary.asStateFlow()

    private fun calculateSummary() {
        _summary.value = calculateBookingSummaryUseCase(_bookings.value)
    }

    fun addBooking(pointA: SelectedPointsData, pointB: SelectedPointsData) {

        val newItem = BookingItem(
            pointA = pointA, pointB = pointB, price = _price.value
        )
        _bookings.update { currentList -> currentList + newItem }
        calculateSummary()
    }

    fun generatePriceOnce() {
        _price.value = generatePriceUseCase()
    }
}