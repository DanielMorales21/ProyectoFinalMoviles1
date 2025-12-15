package com.example.proyectofinalmoviles.data.repository

import com.example.proyectofinalmoviles.data.api.ApiService
import com.example.proyectofinalmoviles.data.model.Review

class ReviewsRepository(private val api: ApiService) {

    suspend fun crearReview(
        paseoId: Int,
        rating: Int,
        comment: String
    ): Review {
        val response = api.crearReview(
            paseoId,
            mapOf("rating" to rating, "comment" to comment)
        )
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error creando review")
        }
    }

    suspend fun getReviews(): List<Review> {
        val response = api.getReviewsPaseador()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error obteniendo reviews")
        }
    }

    suspend fun getReview(id: Int): Review {
        val response = api.getReviewById(id)
        if (response.isSuccessful) {
            return response.body()!!
        } else {
            throw Exception("Error obteniendo review")
        }
    }
}
