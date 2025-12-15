package com.example.proyectofinalmoviles.ui.paseador.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.model.Paseo
import com.example.proyectofinalmoviles.data.repository.PaseosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PaseosPaseadorViewModel(
    private val repository: PaseosRepository
) : ViewModel() {

    private val _pendientes = MutableStateFlow<List<Paseo>>(emptyList())
    val pendientes: StateFlow<List<Paseo>> = _pendientes.asStateFlow()

    private val _aceptados = MutableStateFlow<List<Paseo>>(emptyList())
    val aceptados: StateFlow<List<Paseo>> = _aceptados.asStateFlow()

    private val _historial = MutableStateFlow<List<Paseo>>(emptyList())
    val historial: StateFlow<List<Paseo>> = _historial.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        cargarPendientes()
        cargarAceptados()
        cargarHistorial()
    }

    fun cargarPendientes() {
        viewModelScope.launch {
            try {
                _pendientes.value = repository.getPendientes()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun cargarAceptados() {
        viewModelScope.launch {
            try {
                _aceptados.value = repository.getAceptados()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun cargarHistorial() {
        viewModelScope.launch {
            try {
                _historial.value = repository.getPaseos()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    // Acciones de Paseador
    fun aceptarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.aceptarPaseo(id)
                cargarPendientes()
                cargarAceptados()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun rechazarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.rechazarPaseo(id)
                cargarPendientes()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun iniciarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.iniciarPaseo(id)
                cargarAceptados()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun finalizarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.finalizarPaseo(id)
                cargarAceptados()
                cargarHistorial()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}