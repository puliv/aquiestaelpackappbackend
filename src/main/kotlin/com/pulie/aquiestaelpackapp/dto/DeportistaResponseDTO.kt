package com.pulie.aquiestaelpackapp.dto


data class DeportistaResponseDTO(
    val id: Int?,
    val nombre: String,
    val apellidoMaterno: String,
    val apellidoPaterno: String,
    val rut: String,
    val dv: String,
    val nivel: String,
    val equipo: String,
    var presente: Boolean
)
