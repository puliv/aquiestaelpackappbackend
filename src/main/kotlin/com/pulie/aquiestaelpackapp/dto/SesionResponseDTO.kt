package com.pulie.aquiestaelpackapp.dto


data class SesionResponseDTO(
    val id: Int?,
    val fecha: String,
    val cancha: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int,
    val asistentes: Set<DeportistaResponseDTO>
)
