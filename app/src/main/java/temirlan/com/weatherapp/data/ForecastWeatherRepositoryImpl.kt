package temirlan.com.weatherapp.data

import temirlan.com.weatherapp.domain.ForecastDailyWeather
import temirlan.com.weatherapp.domain.ForecastWeatherRepository

class ForecastWeatherRepositoryImpl(
    private val api: WeatherAPI,
    private val mapper: WeatherMapper
): ForecastWeatherRepository {
    override suspend fun getForecastWeather(city: String): List<ForecastDailyWeather> {
        val response = api.getForecastWeather(city)
        return mapper.mapToForecastWeather(response.forecast.forecastDayList)

    }
}