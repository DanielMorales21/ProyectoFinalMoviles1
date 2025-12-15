package com.example.proyectofinalmoviles.data.model

data class Paseo(
    val id: Int,
    val scheduled_at: String?,
    val duration_minutes: Int?,
    val status: String?, // Usaremos 'status' en la UI en lugar de 'estado'
    val pet: Mascota?,   // Usaremos 'pet' en la UI en lugar de 'mascota'
    val walker: Paseador?
)