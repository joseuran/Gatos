package com.example.gatos.API

import kotlinx.serialization.Serializable

@Serializable
data class BreedResponse(
    val weight: Weight? = null,
    val id: String = "",
    val name: String = "",

    val breed_group: String? = null,
    val cfa_url: String? = null,
    val vetstreet_url: String? = null,
    val vcahospitals_url: String? = null,

    val temperament: String = "",
    val origin: String = "",
    val country_codes: String = "",
    val country_code: String = "",
    val description: String = "",
    val life_span: String = "",

    val indoor: Int = 0,
    val lap: Int? = null,
    val alt_names: String = "",

    val adaptability: Int = 0,
    val affection_level: Int = 0,
    val child_friendly: Int = 0,
    val dog_friendly: Int = 0,
    val energy_level: Int = 0,
    val grooming: Int = 0,
    val health_issues: Int = 0,
    val intelligence: Int = 0,
    val shedding_level: Int = 0,
    val social_needs: Int = 0,
    val stranger_friendly: Int = 0,
    val vocalisation: Int = 0,

    val experimental: Int = 0,
    val hairless: Int = 0,
    val natural: Int = 0,
    val rare: Int = 0,
    val rex: Int = 0,
    val suppressed_tail: Int = 0,
    val short_legs: Int = 0,

    val wikipedia_url: String? = null,
    val hypoallergenic: Int = 0,
    val reference_image_id: String? = null
)

@Serializable
data class Weight(
    val imperial: String = "",
    val metric: String = ""
)

fun BreedResponse.toDomain(): RazasEntidad {
    return RazasEntidad(
        id = id,
        name = name,
        origin = origin,
        description = description,
        temperament = temperament,
        lifeSpan = life_span,
        weightMetric = weight?.metric.orEmpty(),
        intelligence = intelligence,
        affectionLevel = affection_level,
        energyLevel = energy_level,
        referenceImageId = reference_image_id
    )
}