package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.*
import java.time.LocalDateTime

/**
 * Entidad Sesion (Training Session)
 * Representa una sesión de entrenamiento con todos los detalles de la planificación
 * y la lista de asistentes, siguiendo la estructura de SesionRegistroDTO.
 */
@Entity
@Table(name = "sesion")
class Sesion(
    // Fecha y hora de la sesión. Usamos LocalDateTime para mapeo JPA.
    var fecha: LocalDateTime = LocalDateTime.now(),

    // Lugar de entrenamiento
    var cancha: String = "",

    // Nombre descriptivo de la sesión
    var titulo: String = "",

    // Tipo de sesión (ej: "Táctica", "Físico", "Mixto")
    var tipo: String = "",

    // Descripción detallada
    @Column(columnDefinition = "TEXT")
    var descripcion: String = "",

    // Duración en minutos
    var duracion: Int = 0
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null

    /**
     * Relación Muchos a Muchos con Deportista.
     * Esta es la tabla que guarda la asistencia: sesion_asistentes.
     */
    @ManyToMany
    @JoinTable(
        name = "sesion_asistentes", // Nombre de la tabla intermedia
        joinColumns = [JoinColumn(name = "sesion_id")],
        inverseJoinColumns = [JoinColumn(name = "deportista_id")]
    )
    var asistentes: MutableSet<Deportista> = HashSet()

    // Constructor sin argumentos requerido por JPA
    constructor() : this(LocalDateTime.now(), "", "", "", "", 0)
}