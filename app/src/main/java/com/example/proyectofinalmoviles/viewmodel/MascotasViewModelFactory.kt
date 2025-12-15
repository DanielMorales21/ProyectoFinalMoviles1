package com.example.proyectofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.repository.MascotasRepository
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.MascotasViewModel

class MascotasViewModelFactory(
    private val repository: MascotasRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MascotasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MascotasViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}