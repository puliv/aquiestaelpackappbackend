package com.pulie.aquiestaelpackapp.dto

import java.time.LocalDateTime

data class SesionRequestDTO(
    val fecha: LocalDateTime,
    val cancha: String,
    val titulo: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int,
    val asistentes: Set<Int>
)
