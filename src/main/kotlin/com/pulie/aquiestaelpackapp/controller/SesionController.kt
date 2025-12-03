package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.SesionRequestDTO
import com.pulie.aquiestaelpackapp.dto.SesionResponseDTO
import com.pulie.aquiestaelpackapp.service.SesionService
import org.springframework.http.HttpStatus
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

    @GetMapping("/{id}")
    fun obtenerSesionPorId(@PathVariable id: Int): ResponseEntity<SesionResponseDTO> {
        val sesion = sesionService.obtenerSesionPorId(id)
        return if (sesion != null) {
            // Devuelve 200 OK con el cuerpo de la sesión
            ResponseEntity.ok(sesion)
        } else {
            // Devuelve 404 NOT FOUND si la sesión no existe
            ResponseEntity(HttpStatus.NOT_FOUND)
        }
    }
}