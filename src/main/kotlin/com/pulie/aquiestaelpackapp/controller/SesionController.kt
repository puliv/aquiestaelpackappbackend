package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.SesionRequestDTO
import com.pulie.aquiestaelpackapp.dto.SesionResponseDTO
import com.pulie.aquiestaelpackapp.model.Sesion
import com.pulie.aquiestaelpackapp.service.SesionService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/sesion")
class SesionController(
    private val sesionService: SesionService
) {
    @GetMapping
    fun obtenerTodas(): List<SesionResponseDTO> {
        return sesionService.obtenerTodasLasSesiones()
    }

    @PostMapping("/registrarSesion")
    fun crearSesion(@RequestBody dto: SesionRequestDTO): ResponseEntity<SesionResponseDTO> {
        val nueva = sesionService.crearSesion(dto)
        return ResponseEntity.ok(nueva)
    }
}