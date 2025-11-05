package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.DeportistaResponseDTO
import com.pulie.aquiestaelpackapp.dto.SesionRegistroDTO
import com.pulie.aquiestaelpackapp.service.DeportistaService
import com.pulie.aquiestaelpackapp.service.SesionService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/deportistas")
class DeportistaController(
    private val deportistaService: DeportistaService,
    private val sesionService: SesionService // Inyectamos el SesionService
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

    /**
     * NUEVO: Endpoint para registrar una nueva sesión de entrenamiento.
     * Recibe el DTO completo de la sesión.
     */
    @PostMapping("/sesion")
    fun guardarSesion(@RequestBody request: SesionRegistroDTO): ResponseEntity<String> {
        return try {
            val sesionGuardada = sesionService.crearSesion(request)
            ResponseEntity.status(HttpStatus.CREATED).body("Sesión de entrenamiento creada exitosamente con ID: ${sesionGuardada.id}. Título: ${sesionGuardada.titulo}. Asistentes: ${sesionGuardada.asistentes.size}")
        } catch (e: IllegalArgumentException) {
            // Error si algún deportista no es encontrado o la lógica del DTO falla
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.message)
        } catch (e: Exception) {
            // Error interno
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error interno al guardar la sesión: ${e.message}")
        }
    }
}