package com.semeiyan.weatherforecasting.models

data class Weather(
    val temperature: Double,
    val description: String,
    val city: String,
    val humidity: Int,
    val windSpeed: Double
)
