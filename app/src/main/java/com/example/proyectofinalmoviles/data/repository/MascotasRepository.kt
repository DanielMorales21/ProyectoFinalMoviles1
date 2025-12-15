package com.example.proyectofinalmoviles.data.repository

import com.example.proyectofinalmoviles.data.api.ApiService
import com.example.proyectofinalmoviles.data.model.Mascota
import okhttp3.MultipartBody

class MascotasRepository(private val api: ApiService) {

    suspend fun getMascotas(): List<Mascota> {
        val response = api.getMascotas()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error obteniendo mascotas")
        }
    }

    suspend fun crearMascota(
        name: String,
        type: String,
        notes: String,
        foto: MultipartBody.Part?
    ): Mascota {
        val response = api.crearMascota(name, type, notes, foto)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error creando mascota")
        }
    }

    suspend fun editarMascota(
        id: Int,
        name: String,
        type: String,
        notes: String,
        foto: MultipartBody.Part?
    ): Mascota {
        val response = api.editarMascota(id, name, type, notes, foto)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error editando mascota")
        }
    }

    suspend fun eliminarMascota(id: Int) {
        val response = api.eliminarMascota(id)
        if (!response.isSuccessful) {
            throw Exception("Error eliminando mascota")
        }
    }
}
