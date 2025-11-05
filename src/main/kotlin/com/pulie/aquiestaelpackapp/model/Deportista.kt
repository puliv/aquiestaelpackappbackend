package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.ManyToMany

/**
 * Entidad Deportista (Athlete/Player)
 * Incluye los campos básicos para un registro y un hash de contraseña para la seguridad.
 */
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

    // Constructor secundario sin argumentos requerido por JPA
    constructor() : this("", "", "", "", "", "", "")

    // La relación ManyToMany con Sesion se implementará cuando la entidad Sesion esté disponible.
    // @ManyToMany(mappedBy = "asistentes")
    // var sesiones: MutableSet<Sesion> = HashSet()
}