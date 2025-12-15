package com.example.proyectofinalmoviles.ui.cliente.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalmoviles.data.model.Mascota
import com.example.proyectofinalmoviles.data.repository.MascotasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody // Necesitas este import para el tipo de la foto

class MascotasViewModel(
    private val repository: MascotasRepository
) : ViewModel() {

    // Lista de mascotas (Reactiva)
    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    // Estado de carga (Loading)
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    // Estado de error
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        // Carga inicial al crear el ViewModel
        cargarMascotas()
    }

    fun cargarMascotas() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _mascotas.value = repository.getMascotas()
            } catch (e: Exception) {
                _error.value = e.message
            }
            _loading.value = false
        }
    }

    fun eliminarMascota(id: Int) {
        viewModelScope.launch {
            try {
                repository.eliminarMascota(id)
                cargarMascotas()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    // Corregido: Agregado el parámetro 'foto'
    fun guardarMascota(
        nombre: String,
        tipo: String,
        notas: String,
        foto: MultipartBody.Part? = null // Debe venir de la UI
    ) {
        viewModelScope.launch {
            try {
                repository.crearMascota(nombre, tipo, notas, foto)
                cargarMascotas()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    // Corregido: Agregado el parámetro 'foto'
    fun editarMascota(
        id: Int,
        nombre: String,
        tipo: String,
        notas: String,
        foto: MultipartBody.Part? = null // Debe venir de la UI
    ) {
        viewModelScope.launch {
            try {
                repository.editarMascota(id, nombre, tipo, notas, foto)
                cargarMascotas()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}