package com.pulie.aquiestaelpackapp.controller

import org.springframework.web.bind.annotation.*
import com.pulie.aquiestaelpackapp.dto.EntrenadorRegistroDTO
import com.pulie.aquiestaelpackapp.dto.EntrenadorResponseDTO // Importa el DTO de respuesta
import com.pulie.aquiestaelpackapp.service.EntrenadorService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/api/entrenadores")
class EntrenadorController(
    private val entrenadorService: EntrenadorService
) {
    @PostMapping("/registrar")
    fun registrarEntrenador(
        @RequestBody dto: EntrenadorRegistroDTO,
    ): ResponseEntity<EntrenadorResponseDTO> {
        val entrenadorGuardado = entrenadorService.registrarEntrenador(dto)

        val responseDto = EntrenadorResponseDTO(
            id = entrenadorGuardado.id,
            nombre = entrenadorGuardado.nombre,
            apellidoMaterno = entrenadorGuardado.apellidoMaterno,
            apellidoPaterno = entrenadorGuardado.apellidoPaterno,
            rut = entrenadorGuardado.rut,
            dv = entrenadorGuardado.dv,
            email = entrenadorGuardado.email,
            liga = entrenadorGuardado.liga,
            genero = entrenadorGuardado.genero
        )

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(responseDto)
    }
}