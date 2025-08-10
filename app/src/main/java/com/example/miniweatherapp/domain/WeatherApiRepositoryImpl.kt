package com.example.miniweatherapp.domain

import android.util.Log
import com.example.miniweatherapp.data.WeatherApiRepository
import com.example.miniweatherapp.data.WeatherApiService
import com.example.miniweatherapp.data.toWeather
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class WeatherApiRepositoryImpl @Inject constructor (val apiService: WeatherApiService): WeatherApiRepository {
    override suspend fun getWeatherInfoPerCity(city: String): Response<List<Weather>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getWeatherInfoPerCity(city)
                Response.Success(response.toWeather()!!)
            } catch (e: HttpException) {
                Response.Failure(error = "", errorCode = e.code())
            } catch (e: IOException) {
                Response.Failure(error = "Network Failure")
            }
        }
    }
}

sealed class Response<T>(
    var data: T? = null,
    val error: String? = null,
    val errorCode: Int? = null,
) {
    class Success<T>(data: T) : Response<T>(data)
    class Loading<T>(): Response<T>()
    class Failure<T>(error: String, data: T? = null, errorCode: Int? = null) :
        Response<T>(data, error, errorCode)
}