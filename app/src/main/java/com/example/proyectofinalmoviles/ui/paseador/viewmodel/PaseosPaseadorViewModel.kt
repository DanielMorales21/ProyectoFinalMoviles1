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

    // Listas Reactivas
    private val _pendientes = MutableStateFlow<List<Paseo>>(emptyList())
    val pendientes: StateFlow<List<Paseo>> = _pendientes.asStateFlow()

    private val _aceptados = MutableStateFlow<List<Paseo>>(emptyList())
    val aceptados: StateFlow<List<Paseo>> = _aceptados.asStateFlow()

    private val _historial = MutableStateFlow<List<Paseo>>(emptyList())
    val historial: StateFlow<List<Paseo>> = _historial.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        // Carga inicial al crear el ViewModel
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
                // Se asume que getPaseos() en el Repository devuelve el historial para el paseador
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
                cargarPendientes() // Recarga para actualizar las listas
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
                cargarPendientes() // Recarga para actualizar las listas
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun iniciarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.iniciarPaseo(id)
                cargarAceptados() // Se podría recargar para reflejar el estado "En Curso"
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun finalizarPaseo(id: Int) {
        viewModelScope.launch {
            try {
                repository.finalizarPaseo(id)
                cargarAceptados() // Actualiza los aceptados
                cargarHistorial() // Actualiza el historial
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}