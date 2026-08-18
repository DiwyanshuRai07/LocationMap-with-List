package com.mvlchain.presentation.sharedViewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.google.android.gms.maps.model.LatLng
import com.mvlchain.R
import com.mvlchain.core.ui.UiText
import com.mvlchain.domain.model.SelectedPoints
import com.mvlchain.domain.model.SelectedPointsData
import com.mvlchain.domain.usecase.GetAirQualityUseCase
import com.mvlchain.domain.usecase.GetLocationUseCase
import com.mvlchain.presentation.booking.viewmodel.BookingViewModel
import com.mvlchain.presentation.map.LocationStep
import com.mvlchain.presentation.map.state.MapUiState
import com.mvlchain.utils.NavRoutes.BOOKING
import com.mvlchain.utils.NavRoutes.LOCATION
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getAirQualityUseCase: GetAirQualityUseCase,
    private val getLocationUseCase: GetLocationUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MapUiState())
    val state: StateFlow<MapUiState> = _state

    private var isInitialized = false

    private var lastRequestedLocation: LatLng? = null

    fun loadData(lat: Double, lon: Double) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            try {
                val airDeferred = async { getAirQualityUseCase(lat, lon) }
                val locationDeferred = async { getLocationUseCase(lat, lon) }

                val air = airDeferred.await()
                val location = locationDeferred.await()

                _state.update {
                    it.copy(
                        aqi = air.aqi,
                        city = location.city,
                        country = location.countryName,
                        state = location.state,
                        lat = lat,
                        lon = lon,
                        isLoading = false
                    )
                }
            } catch (e: IOException) {
                _state.update {
                    it.copy(
                        isLoading = false, error = UiText.StringResource(R.string.error_no_internet)
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = UiText.StringResource(R.string.error_unknown_generic)
                    )
                }
            }
        }
    }

    fun updateNickname(type: String, nickname: String) {

        _state.update { state ->

            state.copy(
                selectedPoints = state.selectedPoints.copy(

                    pointA = if (type == "A") {
                        state.selectedPoints.pointA?.copy(
                            nickName = nickname
                        )
                    } else {
                        state.selectedPoints.pointA
                    },

                    pointB = if (type == "B") {
                        state.selectedPoints.pointB?.copy(
                            nickName = nickname
                        )
                    } else {
                        state.selectedPoints.pointB
                    }
                )
            )
        }
    }

    fun onMapActionClick(navController: NavController) {

        val current = _state.value

        when (current.step) {

            LocationStep.SET_A -> {

                val pointA = SelectedPointsData(
                    aqi = current.aqi.toString(),
                    city = current.city ?: "",
                    country = current.country ?: "",
                    state = current.state ?: "",
                    lat = current.lat,
                    lon = current.lon
                )

                _state.update {
                    it.copy(
                        selectedPoints = it.selectedPoints.copy(
                            pointA = pointA
                        ), step = LocationStep.SET_B
                    )
                }
            }

            LocationStep.SET_B -> {

                val pointB = SelectedPointsData(
                    aqi = current.aqi.toString(),
                    city = current.city ?: "",
                    country = current.country ?: "",
                    state = current.state ?: "",
                    lat = current.lat,
                    lon = current.lon
                )

                _state.update {
                    it.copy(
                        selectedPoints = it.selectedPoints.copy(
                            pointB = pointB
                        ), step = LocationStep.BOOK
                    )
                }
            }

            LocationStep.BOOK -> {

                navController.navigate(BOOKING)
            }
        }
    }

    fun getPointDisplayName(type: String): String {
        val state = _state.value

        val point = when (type) {
            "A" -> state.selectedPoints.pointA
            "B" -> state.selectedPoints.pointB
            else -> null
        }

        return point?.fullAddress ?: when (type) {
            "A" -> "Point A"
            "B" -> "Point B"
            else -> ""
        }
    }


    fun setLocation(location: LatLng) {

        lastRequestedLocation?.let {

            if (kotlin.math.abs(it.latitude - location.latitude) < 0.000001 && kotlin.math.abs(it.longitude - location.longitude) < 0.000001) {
                return
            }
        }

        lastRequestedLocation = location

        _state.update {
            it.copy(
                selectedLocation = location
            )
        }

        loadData(
            location.latitude, location.longitude
        )
    }

    fun initLocation(location: LatLng) {
        if (!isInitialized && _state.value.selectedLocation == null) {
            _state.value = _state.value.copy(
                selectedLocation = location
            )
            isInitialized = true
        }
    }

    fun addBookingItems(bookingViewModel: BookingViewModel, navController: NavController) {
        val pointA = _state.value.selectedPoints.pointA
        val pointB = _state.value.selectedPoints.pointB

        if (pointA != null && pointB != null) {
            bookingViewModel.addBooking(pointA, pointB)
            navController.navigate(
                LOCATION
            )
        }

    }

    fun resetToInitialSetUp() {

        _state.update {
            it.copy(
                selectedPoints = SelectedPoints(), step = LocationStep.SET_A
            )
        }
    }

}