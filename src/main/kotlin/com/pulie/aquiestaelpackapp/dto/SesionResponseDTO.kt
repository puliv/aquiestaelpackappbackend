package com.pulie.aquiestaelpackapp.dto

import java.time.Instant

/**
 * DTO de salida para devolver los detalles de una Sesión de Entrenamiento al cliente.
 * Se incluyen los IDs de los deportistas asociados, no los objetos completos.
 */
data class SesionResponseDTO(
    val id: Int?,
    val fecha: Instant,
    val cancha: String,
    val titulo: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int,

    // Simplificamos la respuesta enviando solo los IDs
    val idsDeportistas: Set<Int>
)
