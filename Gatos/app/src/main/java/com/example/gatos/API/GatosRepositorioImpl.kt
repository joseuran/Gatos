package com.example.gatos.API

import javax.inject.Inject



class GatosRepositorioImpl @Inject constructor(val api: ApiService) : GatoRepositorio {

    override suspend fun obtenerRaza(
    ): List<RazasEntidad> {

        val response = try {
            api.obtenerRazas()
        } catch (e: Exception) {
            emptyList()
        }

        return response.map { it.toDomain() }
    }

    override suspend fun obtenerImagenes(
        razaId: String, limite: Int
    ): List<ImagenEntidad> {

        val response = try {
            api.obtenerImagenes(
                limit = limite,
                breedId = razaId,
                apiKey = "REPLACE_ME"
            )
        } catch (e: Exception) {
            emptyList()
        }
        return response.map { it.toDomain() }
    }

}