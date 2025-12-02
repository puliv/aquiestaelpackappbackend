package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.*

@Entity
@Table(name = "sesion")
class Sesion(

    var fecha: String = "",
    var cancha: String = "",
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
