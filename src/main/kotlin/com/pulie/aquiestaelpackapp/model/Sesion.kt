package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import java.time.Instant

@Entity
class Sesion(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    var fecha: Instant = Instant.now(),
    var cancha: String = "",
    var titulo: String = "",
    var tipo: String = "",
    var descripcion: String = "",

    // Duración en minutos
    var duracion: Int = 0
) {
    // -------------------------------------------------------------------------
    // RELACIONES JPA
    // -------------------------------------------------------------------------

    // Relación Muchos a Muchos (ManyToMany) con Deportista
    // Una Sesión tiene muchos Deportistas, y un Deportista puede estar en muchas Sesiones.
    // Usamos @ManyToMany y @JoinTable para crear una tabla intermedia (sesion_deportista)
    // para gestionar esta relación.
    @ManyToMany
    @JoinTable(
        name = "sesion_deportista", // Nombre de la tabla intermedia
        joinColumns = [JoinColumn(name = "sesion_id")],
        inverseJoinColumns = [JoinColumn(name = "deportista_id")]
    )
    var listaDeportistas: MutableSet<Deportista> = mutableSetOf()
}
