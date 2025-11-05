package com.pulie.aquiestaelpackapp.repository

import com.pulie.aquiestaelpackapp.model.Entrenador
import org.springframework.data.jpa.repository.JpaRepository

//conexion con bbdd
interface EntrenadorRepository : JpaRepository<Entrenador, Int> {
    fun findByRutAndDv(rut: String, dv: String): Entrenador?
    fun findByEmail(email: String): Entrenador?
}