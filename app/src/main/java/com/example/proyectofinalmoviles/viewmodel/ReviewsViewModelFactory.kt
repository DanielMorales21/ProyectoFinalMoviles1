package com.example.proyectofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.repository.ReviewsRepository
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.ReviewsPaseadorViewModel

class ReviewsViewModelFactory(
    private val repository: ReviewsRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReviewsPaseadorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReviewsPaseadorViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}