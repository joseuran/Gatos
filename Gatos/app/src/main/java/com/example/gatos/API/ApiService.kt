package com.example.gatos.API

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {


    @GET("v1/breeds")
    suspend fun obtenerRazas():List<BreedResponse>

    @GET("v1/images/search")
    suspend fun obtenerImagenes(
        @Query("limit") limit: Int,
        @Query("breed_ids") breedId: String,
        @Query("api_key") apiKey: String
    ): List<ImagenResponse>
}