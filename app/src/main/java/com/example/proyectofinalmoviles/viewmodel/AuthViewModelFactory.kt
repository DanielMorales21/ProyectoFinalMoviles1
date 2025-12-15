package com.example.proyectofinalmoviles.viewmodel // Crea este paquete

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.proyectofinalmoviles.data.repository.AuthRepository
import com.example.proyectofinalmoviles.ui.cliente.viewmodel.AuthClienteViewModel
import com.example.proyectofinalmoviles.ui.paseador.viewmodel.AuthPaseadorViewModel

class AuthViewModelFactory(
    private val repository: AuthRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthClienteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthClienteViewModel(repository) as T
        }

        if (modelClass.isAssignableFrom(AuthPaseadorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthPaseadorViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}