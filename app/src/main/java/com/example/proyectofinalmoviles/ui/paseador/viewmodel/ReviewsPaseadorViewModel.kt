package com.example.proyectofinalmoviles.ui.paseador.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.model.Review
import com.example.proyectofinalmoviles.data.repository.ReviewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReviewsPaseadorViewModel(
    private val repository: ReviewsRepository
) : ViewModel() {

    // Lista de reviews (Reactiva)
    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    // Detalle de review (Reactivo)
    private val _reviewDetalle = MutableStateFlow<Review?>(null)
    val reviewDetalle: StateFlow<Review?> = _reviewDetalle.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        cargarReviews()
    }

    fun cargarReviews() {
        viewModelScope.launch {
            try {
                _reviews.value = repository.getReviews()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun cargarReview(id: Int) {
        viewModelScope.launch {
            try {
                _reviewDetalle.value = repository.getReview(id)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}