package com.example.miniweatherapp.data

import retrofit2.http.POST
import retrofit2.http.Query


interface WeatherApiService {
    @POST("/data/2.5/weather")
    suspend fun getWeatherInfoPerCity(@Query("q") cityName: String): WeatherDto
}