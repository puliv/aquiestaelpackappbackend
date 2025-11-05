package com.pulie.aquiestaelpackapp.dto

import java.time.Instant

data class SesionRegistroDTO(
    val fecha: Instant,
    val cancha: String,
    val titulo: String,
    val tipo: String,
    val descripcion: String,
    val duracion: Int, // minutos

    // Lista de IDs de Deportistas para la relación Many-to-Many
    val idsDeportistas: Set<Int>
)

