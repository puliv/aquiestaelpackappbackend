package com.pulie.aquiestaelpackapp.dto

data class EntrenadorResponseDTO(
    val id: Int?,
    val nombre: String,
    val apellidoMaterno: String,
    val apellidoPaterno: String,
    val rut: String,
    val dv: String,
    val email: String,
    val liga: String,
    val genero: String
)