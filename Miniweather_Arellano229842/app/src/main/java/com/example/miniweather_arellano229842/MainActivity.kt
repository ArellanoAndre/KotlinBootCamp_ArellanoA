package com.example.miniweather_arellano229842

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.example.miniweather_arellano229842.utilities.WeatherService
import java.time.LocalTime

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        WindowCompat.getInsetsController(
            window,
            window.decorView
        ).isAppearanceLightStatusBars = false

        val tvGreeting: TextView = findViewById(R.id.tvGreeting)

        val tvCity: TextView = findViewById(R.id.tvCity)

        val ivWeather: ImageView = findViewById(R.id.ivWeather)

        val tvTemperature: TextView = findViewById(R.id.tvTemperature)

        val tvWeather: TextView = findViewById(R.id.tvWeather)

        // Recibe la ciudad seleccionada
        val citySelected =
            intent.getStringExtra("CITY") ?: "Ciudad de Mexico"

        tvCity.text = citySelected

        // Obtiene la hora actual
        val time = LocalTime.now().hour

        // Saludo según la hora
        when (time) {

            in 5..11 -> {

                tvGreeting.text =
                    getString(R.string.good_morning)
            }

            in 12..19 -> {

                tvGreeting.text =
                    getString(R.string.good_afternoon)
            }

            else -> {

                tvGreeting.text =
                    getString(R.string.good_evening)
            }
        }

        // Crear servicio del clima
        val ws = WeatherService()

        // Obtener clima de la ciudad seleccionada
        val weather =
            ws.getWeather(citySelected)

        // Mostrar temperatura
        tvTemperature.text =
            "${weather.temperature}°"

        // Mostrar estado del clima
        tvWeather.text =
            weather.weatherType

        // Mostrar imagen correspondiente
        when (weather.weatherType) {

            "snowy" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_snowy
                )
            }

            "stormy" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_stormy
                )
            }

            "rainy" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_rainy
                )
            }

            "windy" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_windy
                )
            }

            "cloudy" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_cloudy
                )
            }

            "sunny" -> {

                ivWeather.setImageResource(
                    R.drawable.ic_sunny
                )
            }
        }
    }

    override fun onResume() {

        super.onResume()

        val tvGreeting: TextView =
            findViewById(R.id.tvGreeting)

        val time =
            LocalTime.now().hour

        when (time) {

            in 5..11 -> {

                tvGreeting.text =
                    getString(R.string.good_morning)
            }

            in 12..19 -> {

                tvGreeting.text =
                    getString(R.string.good_afternoon)
            }

            else -> {

                tvGreeting.text =
                    getString(R.string.good_evening)
            }
        }
    }
}