package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import java.time.Instant
import java.util.HashSet

@Entity
class Sesion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null
    var fecha: Instant = Instant.now()
    var cancha: String = ""
    var titulo: String = ""
    var tipo: String = ""
    var descripcion: String = ""
    var duracion: Int = 0 //minutos

//    @ManyToMany
//    @JoinTable(
//        name = "sesion_jugador", // Nombre de la tabla de unión (intermedia)
//        joinColumns = [JoinColumn(name = "sesion_id")], // Columna de esta entidad
//        inverseJoinColumns = [JoinColumn(name = "jugador_id")] // Columna de la entidad Jugador
//    )
//    var asistentes: Set<Deportista> = HashSet()
}