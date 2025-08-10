package com.example.miniweatherapp.data

import com.example.miniweatherapp.domain.Weather
import com.google.gson.annotations.SerializedName

data class WeatherDto(
    @SerializedName("weather")
    val weather: List<WeatherInfoDto>? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("main")
    val main: MainInfo? = null
)

data class WeatherInfoDto(
    val id: String? = null,
    val main: String? = null,
    val description: String? = null,
    val icon: String? = null
)

data class MainInfo(
    val temp: Float? = null
)

fun WeatherDto.toWeather(): List<Weather>? {
    return this.weather?.map {
        Weather(it.main, it.icon, this.name, (this.main?.temp?.kelvinToCelsius()?.toInt()))
    }
}

fun Float.kelvinToCelsius(): Float {
    return this.minus(273.15f)
}
