import com.example.weathercmp.model.WeatherResult
import com.example.weathercmp.networks.NetworkChecker
import com.example.weathercmp.networks.WeatherApi

class WeatherRepository(
    private val networkChecker: NetworkChecker
) {

    suspend fun getWeather(): WeatherResult {

        if (!networkChecker.isNetworkAvailable()) {
            return WeatherResult.NoInternet
        }

        return try {
            val response = WeatherApi.fetchWeather(
                latitude = 28.4601,
                longitude = 77.0264
            )

            WeatherResult.Success(
                temperature = response.current_weather.temperature,
                windSpeed = response.current_weather.windspeed
            )

        } catch (e: Exception) {
            WeatherResult.Error(e.message ?: "Something went wrong")
        }
    }
}
