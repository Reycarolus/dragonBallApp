package com.example.dragonballapp.network

import com.example.dragonballapp.model.DragonBallResponse
import retrofit2.http.GET

interface DragonBallApiService {
    // Le decimos: "Ve a la carpeta 'characters' y trae la respuesta"
    @GET("characters")
    suspend fun getCharacters(): DragonBallResponse
}