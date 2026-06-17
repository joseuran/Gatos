package com.example.gatos.API

import kotlinx.serialization.Serializable

@Serializable
data class ImagenResponse(
    val id: String = "",
    val url: String = "",
    val width: Int = 0,
    val height: Int = 0
)

fun ImagenResponse.toDomain(): ImagenEntidad {
    return ImagenEntidad(
        id = id,
        imageUrl = url,
        width = width,
        height = height
    )
}