package temirlan.com.weatherapp.domain

class GetWeatherUseCase(private val repository: CurrentWeatherRepository) {
    suspend operator fun invoke(city :String): CurrentWeather {
        return repository.getWeather(city)
    }
}

