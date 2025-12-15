package com.example.proyectofinalmoviles.data.repository

import com.example.proyectofinalmoviles.data.api.ApiService
import com.example.proyectofinalmoviles.data.model.Paseo

class PaseosRepository(private val api: ApiService) {

    suspend fun getPaseos(): List<Paseo> {
        val response = api.getPaseos()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error obteniendo paseos")
        }
    }

    suspend fun getPaseo(id: Int): Paseo {
        val response = api.getPaseo(id)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error obteniendo paseo")
        }
    }

    suspend fun crearPaseo(data: Map<String, Any>): Paseo {
        val response = api.crearPaseo(data)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error creando paseo")
        }
    }

    suspend fun getPendientes(): List<Paseo> {
        val response = api.getPaseosPendientes()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error paseos pendientes")
        }
    }

    suspend fun getAceptados(): List<Paseo> {
        val response = api.getPaseosAceptados()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error paseos aceptados")
        }
    }

    suspend fun aceptarPaseo(id: Int) {
        api.aceptarPaseo(id)
    }

    suspend fun rechazarPaseo(id: Int) {
        api.rechazarPaseo(id)
    }

    suspend fun iniciarPaseo(id: Int) {
        api.iniciarPaseo(id)
    }

    suspend fun finalizarPaseo(id: Int) {
        api.finalizarPaseo(id)
    }
}
