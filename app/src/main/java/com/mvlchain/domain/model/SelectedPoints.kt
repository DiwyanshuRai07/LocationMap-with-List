package com.mvlchain.domain.model

data class SelectedPoints(
    var pointA: SelectedPointsData? = null, var pointB: SelectedPointsData? = null
)

data class SelectedPointsData(
    val aqi: String = "",
    val city: String = "",
    val country: String = "",
    val state: String = "",
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val nickName: String = ""
) {

    val fullAddressWithNickName: String?
        get() {

            if (nickName.isNotBlank()) {
                return nickName
            }

            val address = listOf(city, state, country).filter { it.isNotBlank() }.joinToString(", ")

            return address.ifBlank { null }
        }

    val fullAddress: String?
        get() {
            val address = listOf(city, state, country).filter { it.isNotBlank() }.joinToString(", ")

            return address.ifBlank { null }
        }
}