package com.mvlchain.data.api

import com.mvlchain.data.dto.AirQualityDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AirQualityApi {

    @GET("feed/geo:{lat};{lon}/")
    suspend fun getAirQuality(
        @Path("lat") lat: Double, @Path("lon") lon: Double, @Query("token") token: String
    ): AirQualityDto
}