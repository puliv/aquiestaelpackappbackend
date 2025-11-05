package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.DeportistaResponseDTO
import com.pulie.aquiestaelpackapp.service.DeportistaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/deportistas")
class DeportistaController(
    private val deportistaService: DeportistaService
) {
    /**
     * Endpoint para obtener la lista de deportistas predeterminada.
     * La ruta es /api/deportistas (coincide con el cliente Retrofit).
     */
    @GetMapping // Ruta modificada: solo /api/deportistas, ya que el @RequestMapping ya provee la base
    fun obtenerDeportistas(): ResponseEntity<List<DeportistaResponseDTO>> {
        val deportistas = deportistaService.obtenerDeportistas()
        return ResponseEntity.ok(deportistas)
    }
}