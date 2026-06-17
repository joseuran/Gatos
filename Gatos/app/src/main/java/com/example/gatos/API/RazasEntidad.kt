package com.example.gatos.API

data class RazasEntidad(
    val id: String,
    val name: String,
    val origin: String,
    val description: String,
    val temperament: String,
    val lifeSpan: String,
    val weightMetric: String,
    val intelligence: Int,
    val affectionLevel: Int,
    val energyLevel: Int,
    val referenceImageId: String?
)