package com.pulie.aquiestaelpackapp.repository

import com.pulie.aquiestaelpackapp.model.Deportista
import org.springframework.data.jpa.repository.JpaRepository

interface DeportistaRepository : JpaRepository<Deportista, Int>