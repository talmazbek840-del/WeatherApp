package temirlan.com.weatherapp.domain

interface ForecastWeatherRepository {
    suspend fun getForecastWeather(city: String): List<ForecastDailyWeather>
}