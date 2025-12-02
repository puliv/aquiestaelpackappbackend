package com.pulie.aquiestaelpackapp.dto


data class SesionRequestDTO(
    val fecha: String,
    val cancha: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int,
    val asistentes: Set<Int>
)
