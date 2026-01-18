package com.example.dragonballapp.data

import com.example.dragonballapp.network.DragonBallApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

// Contenedor de dependencias
interface AppContainer {
    val dragonBallRepository: DragonBallRepository
}

class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://dragonball-api.com/api/"

    // Configuramos Retrofit (el conector)
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    // Creamos el servicio API
    private val retrofitService: DragonBallApiService by lazy {
        retrofit.create(DragonBallApiService::class.java)
    }

    // Inicializamos el repositorio
    override val dragonBallRepository: DragonBallRepository by lazy {
        NetworkDragonBallRepository(retrofitService)
    }
}