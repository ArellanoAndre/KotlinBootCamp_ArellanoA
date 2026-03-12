package com.example.miniweather_arellano229842.utilities

import com.example.miniweather_arellano229842.domain.Weather

class WeatherService {
    fun getCities():Array<String>{
        return arrayOf("Cuidad de Mexico","Londres","Cuidad Obregon","Mochis","Nogales")
    }
    private fun generateWeather(){
    val temp = (-10..50).random()
    val WeatherTypes = arrayOf("snowy","stormy","rainy","windy","cloudy","sunny")

    var weatherNumber = -1
    when(temp){
        in -10..0 -> weatherNumber = 0
        in 1..18 -> weatherNumber = (0..3).random
        in -10..0 -> weatherNumber = (3..5).random
        in -10..0 -> weatherNumber = (4..5).random
        else -> weatherNumber = 5

        val weather = Weather(temerature = temp,WeatherTypes[weatherNumber])


        fun getWeather(city:String): Weather{
            return generateWeather()
        }
    }
    }
}