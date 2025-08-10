package com.example.miniweatherapp.ui.theme.mainscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.miniweatherapp.domain.Response
import com.example.miniweatherapp.domain.Weather
import com.example.miniweatherapp.domain.WeatherApiRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    val repository: WeatherApiRepositoryImpl,
) : ViewModel() {
    private val _cityState: MutableStateFlow<Response<List<Weather>>?> = MutableStateFlow(null)
     val cityState = _cityState.asStateFlow()

    fun getWeatherByCity(city: String) {
        viewModelScope.launch {
            _cityState.value = repository.getWeatherInfoPerCity(city)
        }
    }
}
