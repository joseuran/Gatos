package com.example.gatos

import com.example.gatos.API.GatoRepositorio
import com.example.gatos.API.RazasEntidad
import javax.inject.Inject


class InfoGato @Inject constructor(
    val authRepository: GatoRepositorio
) {
    suspend operator fun invoke(
    ): List<RazasEntidad>? {
        val response = authRepository.obtenerRaza()
        return response.ifEmpty {
            null
        }
    }
}