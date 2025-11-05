package com.pulie.aquiestaelpackapp.dto

import java.time.LocalDateTime

/**
 * DTO de salida para devolver los detalles de una Sesión de Entrenamiento al cliente.
 * Se incluyen los IDs de los deportistas asociados, no los objetos completos.
 */
data class SesionResponseDTO(
    val id: Int?,
    val fecha: LocalDateTime,
    val cancha: String,
    val titulo: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int,
    // Lista de IDs de Deportistas asistentes
    val idsDeportistas: Set<Int>
)
