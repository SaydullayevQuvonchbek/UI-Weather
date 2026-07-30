package com.mohirdev.weatherapp.model

data class HourlyForecast(
    val time: String,
    val iconRes: Int,
    val temp: String,
    val rainChance: String? = null,
    var isSelected: Boolean = false
)

data class WeeklyForecast(
    val day: String,
    val iconRes: Int,
    val minTemp: String,
    val maxTemp: String
)

data class CityWeather(
    val name: String,
    val temperature: String,
    val condition: String,
    val highLow: String,
    val airQuality: String = "3-Low Health Risk",
    val uvIndex: String = "4",
    val sunrise: String = "5:28 AM",
    val windSpeed: String = "9.7 km/h",
    val rainfall: String = "1.8 mm",
    val feelsLike: String = "18°",
    val humidity: String = "78%"
)
