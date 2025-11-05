package com.pulie.aquiestaelpackapp.repository

import com.pulie.aquiestaelpackapp.model.Sesion
import org.springframework.data.jpa.repository.JpaRepository

interface SesionRepository : JpaRepository<Sesion, Int> {}