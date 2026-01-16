package temirlan.com.weatherapp.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import temirlan.com.weatherapp.domain.CurrentWeather
import temirlan.com.weatherapp.domain.ForecastDailyWeather
import temirlan.com.weatherapp.domain.GetForecastUseCase
import temirlan.com.weatherapp.domain.GetWeatherUseCase



class WeatherViewModel (
    private val getWeatherUseCase: GetWeatherUseCase,
    private val getForecastUseCase: GetForecastUseCase
) : ViewModel() {
     val currentWeather = MutableStateFlow<CurrentWeather?>(null)
     val forecastWeather = MutableStateFlow<List<ForecastDailyWeather>>(emptyList())

    fun loadWeather(city: String) {
        viewModelScope.launch {
            currentWeather.value = getWeatherUseCase(city)
            forecastWeather.value = getForecastUseCase(city)
            Log.d("WeatherVM", "Current weather: $currentWeather")
            Log.d("WeatherVM", "Forecast weather: $forecastWeather")
        }
    }

}