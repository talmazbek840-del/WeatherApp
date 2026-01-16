package temirlan.com.weatherapp.domain

interface CurrentWeatherRepository {
    suspend fun getWeather(city: String): CurrentWeather
}