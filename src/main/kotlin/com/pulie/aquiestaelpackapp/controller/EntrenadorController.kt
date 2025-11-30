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

    @PostMapping("/registrar")
    fun registrarEntrenador(@RequestBody dto: EntrenadorRegistroDTO): ResponseEntity<EntrenadorResponseDTO> {
        val nuevoEntrenador = entrenadorService.registrarEntrenador(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEntrenador)
    }

    @PostMapping("/login")
    fun loginEntrenador(@RequestBody dto: LoginDTO): ResponseEntity<EntrenadorResponseDTO> {
        val entrenadorLogeado = entrenadorService.loginEntrenador(dto)
        return ResponseEntity.ok(entrenadorLogeado)
    }
}