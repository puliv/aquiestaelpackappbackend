package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.EntrenadorRegistroDTO
import com.pulie.aquiestaelpackapp.dto.EntrenadorResponseDTO
import com.pulie.aquiestaelpackapp.dto.LoginDTO
import com.pulie.aquiestaelpackapp.service.EntrenadorService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/entrenadores")
class EntrenadorController(
    private val entrenadorService: EntrenadorService
) {

    /**
     * Endpoint para registrar un nuevo entrenador.
     * URL: POST /api/entrenadores/registrar
     * Acceso: PÚBLICO
     */
    @PostMapping("/registrar")
    fun registrarEntrenador(@RequestBody dto: EntrenadorRegistroDTO): ResponseEntity<EntrenadorResponseDTO> {
        val nuevoEntrenador = entrenadorService.registrarEntrenador(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEntrenador)
    }

    /**
     * Endpoint para iniciar sesión (Login).
     * URL: POST /api/entrenadores/login
     * Acceso: PÚBLICO (ya que el usuario no está logeado al iniciar sesión)
     */
    @PostMapping("/login")
    fun loginEntrenador(@RequestBody dto: LoginDTO): ResponseEntity<EntrenadorResponseDTO> {
        // El servicio maneja la búsqueda, la validación de la contraseña
        val entrenadorLogeado = entrenadorService.loginEntrenador(dto)
        // Si todo sale bien, devuelve 200 OK con el DTO del entrenador.
        return ResponseEntity.ok(entrenadorLogeado)
    }
}