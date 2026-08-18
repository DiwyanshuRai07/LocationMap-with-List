package com.mvlchain.data.api

import com.mvlchain.data.dto.LocationDto
import retrofit2.http.GET
import retrofit2.http.Query

interface LocationApi {

    @GET("data/reverse-geocode-client")
    suspend fun getLocation(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("localityLanguage") language: String = "en"
    ): LocationDto
}