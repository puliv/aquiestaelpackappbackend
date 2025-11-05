package com.pulie.aquiestaelpackapp.controller

import org.springframework.web.bind.annotation.*
import com.pulie.aquiestaelpackapp.dto.EntrenadorRegistroDTO
import com.pulie.aquiestaelpackapp.dto.EntrenadorResponseDTO // Importa el DTO de respuesta
import com.pulie.aquiestaelpackapp.dto.LoginDTO
import com.pulie.aquiestaelpackapp.service.EntrenadorService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.web.server.ResponseStatusException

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

    @PostMapping("/login")
    fun login(@RequestBody dto: LoginDTO): ResponseEntity<EntrenadorResponseDTO> {
        return try {
            val entrenador = entrenadorService.login(dto)

            val responseDto = EntrenadorResponseDTO(
                id = entrenador.id,
                nombre = entrenador.nombre,
                apellidoMaterno = entrenador.apellidoMaterno,
                apellidoPaterno = entrenador.apellidoPaterno,
                rut = entrenador.rut,
                dv = entrenador.dv,
                email = entrenador.email,
                liga = entrenador.liga,
                genero = entrenador.genero
            )

            ResponseEntity.ok(responseDto)
        } catch (e: BadCredentialsException) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, e.message)
        }
    }
}