package com.mvlchain.domain.repository

import com.mvlchain.domain.model.AirQuality
import com.mvlchain.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    suspend fun getAirQuality(lat: Double, lon: Double): AirQuality
    suspend fun getLocation(lat: Double, lon: Double): Location
}