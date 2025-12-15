package com.example.proyectofinalmoviles.data.di

import com.example.proyectofinalmoviles.data.api.ApiService
import com.example.proyectofinalmoviles.data.api.RetrofitClient
import com.example.proyectofinalmoviles.data.repository.*
import com.example.proyectofinalmoviles.data.storage.TokenManager

interface AppContainer {
    val authRepository: AuthRepository
    val mascotasRepository: MascotasRepository
    val paseadorRepository: PaseadorRepository
    val paseosRepository: PaseosRepository
    val reviewsRepository: ReviewsRepository
    val apiService: ApiService
}

class DefaultAppContainer(
    // Recibe la dependencia que necesita para construir el ApiService
    tokenManager: TokenManager
) : AppContainer {

    // 1. Inicialización de ApiService usando tu Singleton existente (RetrofitClient)
    override val apiService: ApiService by lazy {
        RetrofitClient.getInstance(tokenManager)
    }

    // 2. Inicialización de Repositorios, pasando el ApiService
    override val authRepository: AuthRepository by lazy {
        AuthRepository(apiService)
    }

    override val mascotasRepository: MascotasRepository by lazy {
        MascotasRepository(apiService)
    }

    override val paseadorRepository: PaseadorRepository by lazy {
        PaseadorRepository(apiService)
    }

    override val paseosRepository: PaseosRepository by lazy {
        PaseosRepository(apiService)
    }

    override val reviewsRepository: ReviewsRepository by lazy {
        ReviewsRepository(apiService)
    }
}