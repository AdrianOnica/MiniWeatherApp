package com.example.miniweatherapp.data

import com.example.miniweatherapp.domain.Response
import com.example.miniweatherapp.domain.Weather

interface WeatherApiRepository {
    suspend fun getWeatherInfoPerCity(city: String): Response<List<Weather>>
}