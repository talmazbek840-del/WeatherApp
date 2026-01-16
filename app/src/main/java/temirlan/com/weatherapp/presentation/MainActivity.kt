package temirlan.com.weatherapp.presentation


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import temirlan.com.weatherapp.domain.CurrentWeather
import temirlan.com.weatherapp.domain.ForecastDailyWeather


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                WeatherAppScreen()
            }
        }
    }
}

@Composable
fun WeatherAppScreen(viewModel: WeatherViewModel = koinViewModel()) {
    var state by remember { mutableStateOf("") }
    val currentWeatherState by viewModel.currentWeather.collectAsState()
    val forecastState by viewModel.forecastWeather.collectAsState()
    var city by remember { mutableStateOf("Bishkek") }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth()

        ) {

            SearchBar(
                city = city,
                onCityChange = { city = it },
                onSearch = {
                    viewModel.loadWeather(city)
                    city = viewModel.currentWeather.value?.location ?: city

                })

            CurrentWeatherCard(
                city = city,
                currentWeather = currentWeatherState
            )

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    forecastState.forEach {
                        ForecastWeatherCard(
                            Modifier.weight(1f)
                                .fillMaxWidth(),
                            forecastDailyWeather = it
                        )
                    }
                }

        }
    }
}

@Composable
fun SearchBar(
    city: String, onCityChange: (String) -> Unit, onSearch: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TextField(
                modifier = Modifier.weight(1f),
                value = city,
                onValueChange = onCityChange,
                label = { Text("Enter city") },
                singleLine = true
            )
            Spacer(modifier = Modifier.width(1.dp))
            IconButton(onClick = onSearch) {
                Icon(Icons.Default.Search, contentDescription = "Search")
            }
        }
    }
}

@Composable
fun CurrentWeatherCard(
    city: String,
    currentWeather: CurrentWeather?
) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(16.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {

                Text(
                    text = city,
                    style = MaterialTheme.typography.headlineLarge
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            modifier = Modifier.size(64.dp),
                            model = currentWeather?.iconUrl,
                            contentDescription = null
                        )
                        Text(
                            text = "${currentWeather?.temperature}°C",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                    Column {
                        Text(
                            modifier = Modifier.padding(start = 4.dp),
                            text = "${currentWeather?.description}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            modifier = Modifier.padding(start = 4.dp),
                            text = "Feels like ${currentWeather?.feelsLike}°C",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                ParamsShowScreen(
                    "Humidity",
                    "${currentWeather?.humidity}%"
                )
                ParamsShowScreen(
                    "Wind speed",
                    "${currentWeather?.windSpeed}km/h"
                )
            }
        }
    }
}

@Composable
fun ForecastWeatherCard(
    modifier: Modifier,
    forecastDailyWeather: ForecastDailyWeather?
) {
    Card(
        modifier = Modifier
            .shadow(2.dp, shape = CardDefaults.shape)
            .padding(2.dp),
        shape = CardDefaults.shape,
    ){
        Column (

            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                modifier = Modifier.drawBehind {
                    drawLine(
                        color = Color.Black,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 1.dp.toPx()
                    )
                },
                text = forecastDailyWeather?.date ?: "",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "${forecastDailyWeather?.minTemp.toString()}°C",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "${forecastDailyWeather?.maxTemp.toString()}°C",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

@Composable
fun ParamsShowScreen(
    description: String,
    value: String) {
    Card(
            modifier = Modifier
                .shadow(2.dp, shape = CardDefaults.shape)
                .padding(2.dp),
            shape = CardDefaults.shape
        ) {
            Row {
                Text(
                    modifier = Modifier.padding(2.dp),
                    text = description,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    modifier = Modifier.padding(2.dp),
                    text = value,
                    style = MaterialTheme.typography.titleMedium
                )
        }
    }
}

