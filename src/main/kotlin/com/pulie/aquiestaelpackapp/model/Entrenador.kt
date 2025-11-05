package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Entrenador(
    var nombre: String,
    var apellidoMaterno: String,
    var apellidoPaterno: String,
    var rut: String,
    var dv: String,
    var email: String,
    val contrasena: String,
    var liga: String,
    var genero: String
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null
    var passwordHash: String = contrasena // Inicializa el campo con el valor del constructor
}
