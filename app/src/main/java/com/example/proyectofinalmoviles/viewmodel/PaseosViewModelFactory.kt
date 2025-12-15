package com.example.proyectofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.repository.PaseosRepository
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.PaseosClienteViewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.PaseosPaseadorViewModel

class PaseosViewModelFactory(
    private val repository: PaseosRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PaseosClienteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PaseosClienteViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(PaseosPaseadorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PaseosPaseadorViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}