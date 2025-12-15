package com.example.proyectofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.repository.PaseadorRepository
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.PaseadorDetalleViewModel

class PaseadorDetalleViewModelFactory(
    private val repository: PaseadorRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PaseadorDetalleViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PaseadorDetalleViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}