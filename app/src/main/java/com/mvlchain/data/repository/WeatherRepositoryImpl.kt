package com.mvlchain.data.repository

import com.mvlchain.BuildConfig
import com.mvlchain.data.api.AirQualityApi
import com.mvlchain.data.api.LocationApi
import com.mvlchain.domain.model.AirQuality
import com.mvlchain.domain.model.Location
import com.mvlchain.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val airQualityApi: AirQualityApi, private val locationApi: LocationApi
) : WeatherRepository {

    override suspend fun getAirQuality(
        lat: Double, lon: Double
    ): AirQuality {
        val response = airQualityApi.getAirQuality(
            lat = lat, lon = lon, token = BuildConfig.AIR_QUALITY_TOKEN
        )

        return AirQuality(
            aqi = response.data.aqi
        )
    }

    override suspend fun getLocation(
        lat: Double, lon: Double
    ): Location {
        val response = locationApi.getLocation(
            latitude = lat, longitude = lon
        )

        return Location(
            city = response.city ?: "",
            countryName = response.countryName ?: "",
            state = response.principalSubdivision ?: ""
        )
    }
}