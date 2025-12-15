package com.example.proyectofinalmoviles.ui.cliente.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.model.Paseador
import com.example.proyectofinalmoviles.data.repository.PaseadorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PaseadorDetalleViewModel(
    private val repository: PaseadorRepository
) : ViewModel() {

    // Lista de paseadores cercanos (AÑADIDA)
    private val _paseadores = MutableStateFlow<List<Paseador>>(emptyList())
    val paseadores: StateFlow<List<Paseador>> = _paseadores.asStateFlow()

    // Detalle del paseador
    private val _paseador = MutableStateFlow<Paseador?>(null)
    val paseador: StateFlow<Paseador?> = _paseador.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Carga la lista de paseadores cercanos (usado en ListaPaseadoresScreen)
    fun cargarPaseadoresCercanos(lat: Double, lng: Double) {
        viewModelScope.launch {
            _error.value = null
            try {
                _paseadores.value = repository.paseadoresCercanos(lat, lng)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    // Carga el detalle de un solo paseador (usado en DetallePaseadorScreen)
    fun cargarPaseador(id: Int) {
        viewModelScope.launch {
            _error.value = null
            try {
                _paseador.value = repository.getPaseador(id)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}