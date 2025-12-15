package com.example.proyectofinalmoviles.data.repository

import com.example.proyectofinalmoviles.data.api.ApiService
import okhttp3.MultipartBody
import retrofit2.Response

class AuthRepository(private val api: ApiService) {

    // ---------- CLIENTE ----------

    suspend fun loginCliente(
        email: String,
        password: String
    ): Response<Map<String, String>> {
        return api.loginCliente(
            mapOf(
                "email" to email,
                "password" to password
            )
        )
    }

    suspend fun registrarCliente(
        email: String,
        fullname: String,
        password: String,
        foto: MultipartBody.Part?
    ): Response<Map<String, Any>> {
        return api.registrarCliente(email, fullname, password, foto)
    }

    // ---------- PASEADOR ----------

    suspend fun loginPaseador(
        email: String,
        password: String
    ): Response<Map<String, String>> {
        return api.loginPaseador(
            mapOf(
                "email" to email,
                "password" to password
            )
        )
    }

    suspend fun registrarPaseador(
        email: String,
        fullname: String,
        password: String,
        foto: MultipartBody.Part?
    ): Response<Map<String, Any>> {
        return api.registrarPaseador(email, fullname, password, foto)
    }
}
