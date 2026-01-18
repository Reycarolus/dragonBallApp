package com.example.dragonballapp.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys

// 1. La "caja" que envuelve todo (porque la API devuelve paginación)
@Serializable
@JsonIgnoreUnknownKeys
data class DragonBallResponse(
    val items: List<DragonBallCharacter>
)

// 2. El Personaje en sí
@Serializable
@JsonIgnoreUnknownKeys
data class DragonBallCharacter(
    val id: Int,
    val name: String,
    val ki: String,
    val race: String,
    val description: String,
    val image: String // ¡La URL de la foto!
)