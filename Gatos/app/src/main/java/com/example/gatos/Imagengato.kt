package com.example.gatos

import com.example.gatos.API.GatoRepositorio
import com.example.gatos.API.ImagenEntidad
import javax.inject.Inject
import kotlin.collections.ifEmpty


class ImagenGato @Inject constructor(
    val authRepository: GatoRepositorio
) {
    suspend operator fun invoke(raza: String,limite :Int): List<ImagenEntidad>? {
        val response = authRepository.obtenerImagenes(razaId = raza, limite = limite )
        return response.ifEmpty {
            null
        }
    }
}
