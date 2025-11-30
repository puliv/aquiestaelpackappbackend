package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany

@Entity
class Deportista(
    var nombre: String = "",
    var apellidoMaterno: String = "",
    var apellidoPaterno: String = "",
    var rut: String = "",
    var dv: String = "",
    var nivel: String = "",
    var equipo: String = "",
    var presente: Boolean = false
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null

    @ManyToMany(mappedBy = "asistentes")
    var sesiones: MutableSet<Sesion> = mutableSetOf()

    constructor() : this(
        "", "", "", "", "", "", "", false
    )
}