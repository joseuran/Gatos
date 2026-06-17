package com.example.gatos.API

interface GatoRepositorio {
    suspend fun obtenerRaza(): List<RazasEntidad>

    suspend fun obtenerImagenes(razaId: String, limite:Int): List<ImagenEntidad>

}

