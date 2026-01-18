package com.example.dragonballapp.data

import com.example.dragonballapp.model.DragonBallCharacter
import com.example.dragonballapp.network.DragonBallApiService

interface DragonBallRepository {
    suspend fun getCharacters(): List<DragonBallCharacter>
}

class NetworkDragonBallRepository(
    private val apiService: DragonBallApiService
) : DragonBallRepository {
    override suspend fun getCharacters(): List<DragonBallCharacter> {
        // Aquí está el truco:
        // 1. Llamamos a la API
        // 2. Agarramos la respuesta
        // 3. Devolvemos SOLO la lista (.items), tiramos la caja a la basura.
        return apiService.getCharacters().items
    }
}