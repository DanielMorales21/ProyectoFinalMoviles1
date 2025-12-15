package com.example.proyectofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.storage.TokenManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow // <--- CORRECCIÓN CLAVE
import kotlinx.coroutines.flow.StateFlow       // <--- CORRECCIÓN CLAVE
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class StartViewModel(private val tokenManager: TokenManager) : ViewModel() {

    // Define un estado para la navegación inicial
    sealed class StartDestination {
        object Loading : StartDestination()
        data class NavigateTo(val route: String) : StartDestination()
    }

    private val _startRoute = MutableStateFlow<StartDestination>(StartDestination.Loading)
    val startRoute: StateFlow<StartDestination> = _startRoute.asStateFlow()

    init {
        checkSession()
    }

    private fun checkSession() {
        viewModelScope.launch {
            val token = tokenManager.token.first()
            val role = tokenManager.role.first()

            val route = when {
                token == null -> "splash_role_check"          // No hay sesión, ve a la decisión de rol
                role == "cliente" -> "cliente_flow"           // Cliente loggeado
                role == "paseador" -> "paseador_flow"         // Paseador loggeado
                else -> "splash_role_check"                   // Token o rol inválido, requiere reautenticación
            }

            _startRoute.value = StartDestination.NavigateTo(route)
        }
    }
}