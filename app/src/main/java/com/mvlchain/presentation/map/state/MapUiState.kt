package com.mvlchain.presentation.map.state

import com.google.android.gms.maps.model.LatLng
import com.mvlchain.core.ui.UiText
import com.mvlchain.domain.model.SelectedPoints
import com.mvlchain.presentation.map.LocationStep

data class MapUiState(
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val aqi: Int? = null,
    val city: String? = null,
    val country: String? = null,
    val state: String? = null,
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val selectedLocation: LatLng? = null,
    val selectedPoints: SelectedPoints = SelectedPoints(),
    val step: LocationStep = LocationStep.SET_A
)