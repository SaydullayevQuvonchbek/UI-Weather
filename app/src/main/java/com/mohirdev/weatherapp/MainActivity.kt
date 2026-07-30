package com.mohirdev.weatherapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.mohirdev.weatherapp.adapter.CityAdapter
import com.mohirdev.weatherapp.adapter.HourlyForecastAdapter
import com.mohirdev.weatherapp.adapter.WeeklyForecastAdapter
import com.mohirdev.weatherapp.databinding.ActivityMainBinding
import com.mohirdev.weatherapp.model.CityWeather
import com.mohirdev.weatherapp.model.HourlyForecast
import com.mohirdev.weatherapp.model.WeeklyForecast
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var hourlyAdapter: HourlyForecastAdapter
    private lateinit var weeklyAdapter: WeeklyForecastAdapter

    private val cityList = listOf(
        CityWeather(
            name = "Montreal",
            temperature = "19°",
            condition = "Mostly Clear",
            highLow = "H:24°   L:18°",
            airQuality = "3-Low Health Risk",
            uvIndex = "4",
            sunrise = "5:28 AM",
            windSpeed = "9.7 km/h",
            rainfall = "1.8 mm",
            feelsLike = "18°",
            humidity = "78%"
        ),
        CityWeather(
            name = "Tashkent",
            temperature = "32°",
            condition = "Sunny",
            highLow = "H:35°   L:22°",
            airQuality = "1-Good",
            uvIndex = "8",
            sunrise = "5:45 AM",
            windSpeed = "12.4 km/h",
            rainfall = "0.0 mm",
            feelsLike = "34°",
            humidity = "28%"
        ),
        CityWeather(
            name = "London",
            temperature = "15°",
            condition = "Rainy",
            highLow = "H:18°   L:12°",
            airQuality = "2-Good",
            uvIndex = "2",
            sunrise = "6:10 AM",
            windSpeed = "18.0 km/h",
            rainfall = "4.5 mm",
            feelsLike = "13°",
            humidity = "85%"
        ),
        CityWeather(
            name = "Tokyo",
            temperature = "25°",
            condition = "Clear Night",
            highLow = "H:28°   L:20°",
            airQuality = "2-Moderate",
            uvIndex = "5",
            sunrise = "4:50 AM",
            windSpeed = "7.2 km/h",
            rainfall = "0.2 mm",
            feelsLike = "26°",
            humidity = "65%"
        ),
        CityWeather(
            name = "New York",
            temperature = "22°",
            condition = "Cloudy",
            highLow = "H:26°   L:19°",
            airQuality = "3-Low Health Risk",
            uvIndex = "4",
            sunrise = "5:55 AM",
            windSpeed = "11.0 km/h",
            rainfall = "1.0 mm",
            feelsLike = "22°",
            humidity = "70%"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupTransparentStatusBar()
        setupHourlyForecast()
        setupWeeklyForecast()
        setupTabs()
        setupBottomNav()
    }

    private fun setupTransparentStatusBar() {
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        window.statusBarColor = Color.TRANSPARENT
    }

    private fun setupHourlyForecast() {
        val hourlyItems = listOf(
            HourlyForecast("12 AM", R.drawable.ic_cloud, "19°", "30%", false),
            HourlyForecast("Now", R.drawable.ic_cloud, "19°", null, true),
            HourlyForecast("2 AM", R.drawable.ic_moon, "18°", null, false),
            HourlyForecast("3 AM", R.drawable.ic_moon, "19°", null, false),
            HourlyForecast("4 AM", R.drawable.ic_cloud, "19°", null, false),
            HourlyForecast("5 AM", R.drawable.ic_cloud, "19°", null, false),
            HourlyForecast("6 AM", R.drawable.ic_sun, "20°", null, false),
            HourlyForecast("7 AM", R.drawable.ic_sun, "22°", null, false),
            HourlyForecast("8 AM", R.drawable.ic_sun, "24°", null, false)
        )

        hourlyAdapter = HourlyForecastAdapter(hourlyItems) { selectedItem ->
            Toast.makeText(
                this,
                "Hourly Forecast: ${selectedItem.time} - ${selectedItem.temp}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvHourly.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvHourly.adapter = hourlyAdapter
    }

    private fun setupWeeklyForecast() {
        val weeklyItems = listOf(
            WeeklyForecast("Mon", R.drawable.ic_cloud, "16°", "24°"),
            WeeklyForecast("Tue", R.drawable.ic_rain, "15°", "22°"),
            WeeklyForecast("Wed", R.drawable.ic_sun, "17°", "25°"),
            WeeklyForecast("Thu", R.drawable.ic_cloud, "14°", "21°"),
            WeeklyForecast("Fri", R.drawable.ic_sun, "18°", "27°"),
            WeeklyForecast("Sat", R.drawable.ic_cloud, "16°", "24°"),
            WeeklyForecast("Sun", R.drawable.ic_sun, "17°", "26°")
        )

        weeklyAdapter = WeeklyForecastAdapter(weeklyItems)
        binding.rvWeekly.layoutManager = LinearLayoutManager(this)
        binding.rvWeekly.adapter = weeklyAdapter
    }

    private fun setupTabs() {
        binding.tvTabHourly.setOnClickListener {
            binding.tvTabHourly.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.tvTabHourly.paint.isFakeBoldText = true

            binding.tvTabWeekly.setTextColor(ContextCompat.getColor(this, R.color.text_muted))
            binding.tvTabWeekly.paint.isFakeBoldText = false

            binding.rvHourly.visibility = View.VISIBLE
            binding.rvWeekly.visibility = View.GONE
        }

        binding.tvTabWeekly.setOnClickListener {
            binding.tvTabWeekly.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.tvTabWeekly.paint.isFakeBoldText = true

            binding.tvTabHourly.setTextColor(ContextCompat.getColor(this, R.color.text_muted))
            binding.tvTabHourly.paint.isFakeBoldText = false

            binding.rvHourly.visibility = View.GONE
            binding.rvWeekly.visibility = View.VISIBLE
        }
    }

    private fun setupBottomNav() {
        binding.ivAddCity.setOnClickListener {
            showCitySelectorDialog()
        }
        binding.ivMenu.setOnClickListener {
            showCitySelectorDialog()
        }
        binding.ivMapPin.setOnClickListener {
            showCitySelectorDialog()
        }
    }

    private fun showCitySelectorDialog() {
        val dialog = BottomSheetDialog(this, R.style.Theme_WeatherApp)
        val dialogView = layoutInflater.inflate(R.layout.dialog_city_selector, null)
        dialog.setContentView(dialogView)

        val rvCities = dialogView.findViewById<RecyclerView>(R.id.rvCities)
        rvCities.layoutManager = LinearLayoutManager(this)
        rvCities.adapter = CityAdapter(cityList) { city ->
            applyCityWeather(city)
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun applyCityWeather(city: CityWeather) {
        binding.tvCity.text = city.name
        binding.tvTemp.text = city.temperature
        binding.tvCondition.text = city.condition
        binding.tvHighLow.text = city.highLow

        binding.tvFeelsLike.text = city.feelsLike
        binding.tvHumidity.text = city.humidity

        Toast.makeText(this, "Switched to ${city.name}", Toast.LENGTH_SHORT).show()
    }
}
