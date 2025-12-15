package com.example.proyectofinalmoviles.data.repository

import com.example.proyectofinalmoviles.data.api.ApiService
import com.example.proyectofinalmoviles.data.model.Paseador

class PaseadorRepository(private val api: ApiService) {

    suspend fun paseadoresCercanos(lat: Double, lng: Double): List<Paseador> {
        val response = api.paseadoresCercanos(mapOf("latitude" to lat, "longitude" to lng))
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error obteniendo paseadores")
        }
    }

    suspend fun getPaseador(id: Int): Paseador {
        val response = api.getPaseadorById(id)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error obteniendo paseador")
        }
    }

    suspend fun cambiarDisponibilidad(activo: Boolean) {
        val response = api.cambiarDisponibilidad(mapOf("is_available" to activo))
        if (!response.isSuccessful) {
            throw Exception("Error cambiando disponibilidad")
        }
    }

    suspend fun enviarUbicacion(lat: Double, lng: Double) {
        val response = api.enviarUbicacionPaseador(
            mapOf("latitude" to lat, "longitude" to lng)
        )
        if (!response.isSuccessful) {
            throw Exception("Error enviando ubicación")
        }
    }
}
