package com.example.miniweather_arellano229842.utilities

import com.example.miniweather_arellano229842.domain.Weather

class WeatherService {

    val weatherTypes = arrayOf(
        "snowy",
        "stormy",
        "rainy",
        "windy",
        "cloudy",
        "sunny"
    )

    fun getCities(): Array<String> {

        return arrayOf(
            "Ciudad de Mexico",
            "Londres",
            "Ciudad Obregon",
            "Mochis",
            "Nogales"
        )
    }

    fun generateWeather(): Weather {

        val temp = (-10..50).random()

        val weatherNumber = when (temp) {

            in -10..0 -> 0

            in 1..18 -> (1..4).random()

            in 19..25 -> (4..5).random()

            else -> 5
        }

        return Weather(
            temperature = temp,
            weatherType = weatherTypes[weatherNumber]
        )
    }

    fun getWeather(city: String): Weather {

        return generateWeather()
    }
}