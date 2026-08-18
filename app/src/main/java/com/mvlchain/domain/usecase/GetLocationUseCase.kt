package com.mvlchain.domain.usecase

import com.mvlchain.domain.model.Location
import com.mvlchain.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    // Removed the Flow wrapper. Now returns Location directly.
    suspend operator fun invoke(
        lat: Double, lon: Double
    ): Location {

        return repository.getLocation(lat, lon)
    }
}