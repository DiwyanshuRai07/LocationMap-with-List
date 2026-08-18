package com.mvlchain.data.dto

import com.google.gson.annotations.SerializedName

data class AirQualityDto(
    @SerializedName("status") val status: String,

    @SerializedName("data") val data: AirData
)

data class AirData(
    @SerializedName("aqi") val aqi: Int
)