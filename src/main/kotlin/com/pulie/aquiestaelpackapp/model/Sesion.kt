package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "sesion")
class Sesion(

    var fecha: LocalDateTime = LocalDateTime.now(),
    var cancha: String = "",
    var titulo: String = "",
    var tipo: String = "",
    var descripcion: String = "",
    var duracion: Int = 0,

    @ManyToMany
    @JoinTable(
        name = "asistentes",
        joinColumns = [JoinColumn(name = "sesion_id")],
        inverseJoinColumns = [JoinColumn(name = "deportista_id")]
    )
    var asistentes: MutableSet<Deportista> = mutableSetOf()

) {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null
}
