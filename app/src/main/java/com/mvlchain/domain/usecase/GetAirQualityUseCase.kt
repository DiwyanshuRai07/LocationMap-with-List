package com.mvlchain.domain.usecase

import com.mvlchain.domain.model.AirQuality
import com.mvlchain.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAirQualityUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    // Simply calls the suspend function directly
    suspend operator fun invoke(lat: Double, lon: Double): AirQuality {
        return repository.getAirQuality(lat, lon)
    }
}
