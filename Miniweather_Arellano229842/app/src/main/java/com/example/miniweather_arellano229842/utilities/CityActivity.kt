package com.example.miniweather_arellano229842.utilities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miniweather_arellano229842.MainActivity
import com.example.miniweather_arellano229842.R

class CityActivity : AppCompatActivity() {

    var citySelected: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_city)

        WindowCompat.getInsetsController(
            window,
            window.decorView
        ).isAppearanceLightStatusBars = false

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        val service: WeatherService = WeatherService()

        val button = findViewById<Button>(R.id.btn_save_city)

        val citySelector = findViewById<Spinner>(R.id.city_selector)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            service.getCities()
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        citySelector.adapter = adapter

        citySelector.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    citySelected = service.getCities()[position]
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }
            }

        button.setOnClickListener {

            val intent = Intent(
                this,
                MainActivity::class.java
            )

            intent.putExtra(
                "CITY",
                citySelected
            )

            startActivity(intent)
        }
    }
}