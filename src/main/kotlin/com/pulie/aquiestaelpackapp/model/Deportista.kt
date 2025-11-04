package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany
import java.util.HashSet

@Entity
class Deportista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null
    var nombre: String = ""

    // **Relación Inversa (Opcional):**
    // En una relación ManyToMany, un lado debe ser el "dueño" (Sesion).
    // Aquí solo mapeamos la relación sin crear una columna adicional en la tabla 'Jugador'.
//    @ManyToMany(mappedBy = "asistentes")
//    var sesiones: Set<Sesion> = HashSet()
}