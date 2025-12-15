package com.example.proyectofinalmoviles.data.api

import com.example.proyectofinalmoviles.data.model.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    //  AUTH CLIENTE

    @POST("auth/clientlogin")
    suspend fun loginCliente(
        @Body body: Map<String, String>
    ): Response<Map<String, String>>

    @Multipart
    @POST("auth/clientregister")
    suspend fun registrarCliente(
        @Part("email") email: String,
        @Part("fullname") fullname: String,
        @Part("password") password: String,
        @Part foto: MultipartBody.Part?
    ): Response<Map<String, Any>>


    //  AUTH PASEADOR

    @POST("auth/walkerlogin")
    suspend fun loginPaseador(
        @Body body: Map<String, String>
    ): Response<Map<String, String>>

    @Multipart
    @POST("auth/walkerregister")
    suspend fun registrarPaseador(
        @Part("email") email: String,
        @Part("fullname") fullname: String,
        @Part("password") password: String,
        @Part foto: MultipartBody.Part?
    ): Response<Map<String, Any>>

    //  MASCOTAS CLIENTE

    @GET("pets")
    suspend fun getMascotas(): Response<List<Mascota>>

    @Multipart
    @POST("pets")
    suspend fun crearMascota(
        @Part("name") name: String,
        @Part("type") type: String,
        @Part("notes") notes: String,
        @Part foto: MultipartBody.Part?
    ): Response<Mascota>

    @Multipart
    @PUT("pets/{id}")
    suspend fun editarMascota(
        @Path("id") id: Int,
        @Part("name") name: String,
        @Part("type") type: String,
        @Part("notes") notes: String,
        @Part foto: MultipartBody.Part?
    ): Response<Mascota>

    @DELETE("pets/{id}")
    suspend fun eliminarMascota(@Path("id") id: Int): Response<Unit>


    //  PASEADORES

    @POST("walkers/nearby")
    suspend fun paseadoresCercanos(
        @Body body: Map<String, Double> // lat, lng
    ): Response<List<Paseador>>

    @GET("walkers/{id}")
    suspend fun getPaseadorById(@Path("id") id: Int): Response<Paseador>

    @POST("walkers/availability")
    suspend fun cambiarDisponibilidad(
        @Body body: Map<String, Boolean>
    ): Response<Disponibilidad>

    @POST("walkers/location")
    suspend fun enviarUbicacionPaseador(
        @Body body: Map<String, Double>
    ): Response<Unit>

    //  PASEOS (CLIENTE)

    @GET("walks")
    suspend fun getPaseos(): Response<List<Paseo>>

    @GET("walks/{id}")
    suspend fun getPaseo(@Path("id") id: Int): Response<Paseo>

    @POST("walks")
    suspend fun crearPaseo(
        @Body body: Map<String, Any>
    ): Response<Paseo>

    @GET("walks/{id}/photos")
    suspend fun getFotosPaseo(
        @Path("id") id: Int
    ): Response<List<FotoPaseo>>

    @POST("walks/{id}/review")
    suspend fun crearReview(
        @Path("id") id: Int,
        @Body body: Map<String, Any>
    ): Response<Review>


    //  PASEOS (PASEADOR)

    @GET("walks/pending")
    suspend fun getPaseosPendientes(): Response<List<Paseo>>

    @GET("walks/accepted")
    suspend fun getPaseosAceptados(): Response<List<Paseo>>

    @POST("walks/{id}/accept")
    suspend fun aceptarPaseo(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/reject")
    suspend fun rechazarPaseo(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/start")
    suspend fun iniciarPaseo(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/end")
    suspend fun finalizarPaseo(@Path("id") id: Int): Response<Unit>

    @Multipart
    @POST("walks/{id}/photo")
    suspend fun subirFotoPaseo(
        @Path("id") id: Int,
        @Part foto: MultipartBody.Part
    ): Response<FotoPaseo>


    //  REVIEWS PASEADOR

    @GET("reviews")
    suspend fun getReviewsPaseador(): Response<List<Review>>

    @GET("reviews/{id}")
    suspend fun getReviewById(
        @Path("id") id: Int
    ): Response<Review>
}