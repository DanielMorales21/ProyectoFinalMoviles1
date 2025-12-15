package com.example.proyectofinalmoviles.ui.cliente.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody // Necesario para el parámetro foto

class AuthClienteViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    // CORRECCIÓN: Usamos StateFlow para que la UI pueda observar
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val response = repository.loginCliente(email, password)

                if (response.isSuccessful) {
                    // Aquí DEBERÍAS guardar el token: response.body()?.get("access_token")
                    onSuccess()
                } else {
                    _error.value = response.errorBody()?.string() ?: "Error al iniciar sesión"
                }
            } catch (e: Exception) {
                _error.value = "Error de red: ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }

    fun register(
        email: String,
        fullname: String,
        password: String,
        foto: MultipartBody.Part?,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val response = repository.registrarCliente(email, fullname, password, foto)

                if (response.isSuccessful) {
                    onSuccess()
                } else {
                    _error.value = response.errorBody()?.string() ?: "Error al registrarse"
                }
            } catch (e: Exception) {
                _error.value = "Error de red: ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }
}