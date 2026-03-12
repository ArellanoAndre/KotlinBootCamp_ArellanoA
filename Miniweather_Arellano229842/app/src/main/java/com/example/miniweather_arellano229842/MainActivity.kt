package com.example.miniweather_arellano229842

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.miniweather_arellano229842.utilities.WeatherService

class ActivityMain : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Variables declaradas e inicializadas dentro de onCreate
        val tvGreeting: TextView = findViewById(R.id.tvGreeting)
        val tvCity: TextView = findViewById(R.id.tvCity)
        val ivWeather: ImageView = findViewById(R.id.ivWeather)
        val tvTemperature: TextView = findViewById(R.id.tvTemperature)
        val tvWeather: TextView = findViewById(R.id.tvWeather)

        val ws = WeatherService()
        val cities = ws.getCities()
        tvCity.text = cities[0]
        val weather = ws.getWeather(city = cities[0])
        tvTemperature.text = "${Wweather.temperature}"

        when(Wweather.weatherType){
            "snowy" -> weatherType
        }



        // Valores iniciales
        tvGreeting.text = "Hola"
        tvCity.text = "Hermosillo"
        tvTemperature.text = "30°"
        tvWeather.text = "Sunny"
        ivWeather.setImageResource(R.drawable.ic_sunny)
    }
}
