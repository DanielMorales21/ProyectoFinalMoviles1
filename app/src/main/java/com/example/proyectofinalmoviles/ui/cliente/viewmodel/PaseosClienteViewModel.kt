package com.example.proyectofinalmoviles.ui.cliente.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.model.Paseo
import com.example.proyectofinalmoviles.data.repository.PaseosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PaseosClienteViewModel(
    private val repository: PaseosRepository
) : ViewModel() {

    // Lista de paseos (Reactiva)
    private val _paseos = MutableStateFlow<List<Paseo>>(emptyList())
    val paseos: StateFlow<List<Paseo>> = _paseos.asStateFlow()

    // Estado de Carga (AÑADIDO)
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow() // <--- EXPUESTO CORRECTAMENTE

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        cargarPaseos()
    }

    fun cargarPaseos() {
        viewModelScope.launch {
            _loading.value = true // INICIA CARGA
            _error.value = null
            try {
                _paseos.value = repository.getPaseos()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false // FINALIZA CARGA
            }
        }
    }

    // Corregido: Recibe todos los datos y arma el Map esperado por el Repository
    fun crearPaseo(
        walkerId: Int,
        mascotaId: Int,
        fecha: String,
        hora: String,
        duracionMinutos: Int,
        nota: String
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                val data = mapOf(
                    "walker_id" to walkerId,
                    "pet_id" to mascotaId,
                    "date" to fecha,
                    "time" to hora,
                    "duration" to duracionMinutos,
                    "notes" to nota
                )
                repository.crearPaseo(data)
                cargarPaseos()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    // Función para que el cliente deje un review (según consigna)
    fun dejarReview(paseoId: Int, rating: Int, comment: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                // Asumiendo que esta lógica está en el ReviewRepository o se llama desde aquí
                // repository.crearReview(paseoId, rating, comment)
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}