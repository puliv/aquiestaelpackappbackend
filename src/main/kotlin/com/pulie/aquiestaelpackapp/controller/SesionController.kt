package com.pulie.aquiestaelpackapp.controller

import com.pulie.aquiestaelpackapp.dto.SesionRegistroDTO
import com.pulie.aquiestaelpackapp.dto.SesionResponseDTO
import com.pulie.aquiestaelpackapp.service.SesionService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/sesiones")
class SesionController(
    private val sesionService: SesionService
) {
    /**
     * Endpoint para crear una nueva Sesión de Entrenamiento.
     * URL: POST /api/sesiones
     */
    @PostMapping
    fun crearSesion(
        @RequestBody dto: SesionRegistroDTO,
    ): ResponseEntity<SesionResponseDTO> {
        val sesionGuardada = sesionService.crearSesion(dto)

        // Mapeo de la entidad Sesion a SesionResponseDTO para la respuesta
        val responseDto = SesionResponseDTO(
            id = sesionGuardada.id,
            fecha = sesionGuardada.fecha,
            cancha = sesionGuardada.cancha,
            titulo = sesionGuardada.titulo,
            tipo = sesionGuardada.tipo,
            descripcion = sesionGuardada.descripcion,
            duracion = sesionGuardada.duracion,
            idsDeportistas = sesionGuardada.listaDeportistas.mapNotNull { it.id }.toSet()
        )

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(responseDto)
    }

    /**
     * Endpoint para obtener todas las Sesiones de Entrenamiento.
     * URL: GET /api/sesiones
     */
    @GetMapping
    fun obtenerTodasLasSesiones(): ResponseEntity<List<SesionResponseDTO>> {
        val sesiones = sesionService.obtenerTodasLasSesiones()

        // Mapear la lista de entidades a lista de DTOs
        val responseDtos = sesiones.map { sesion ->
            SesionResponseDTO(
                id = sesion.id,
                fecha = sesion.fecha,
                cancha = sesion.cancha,
                titulo = sesion.titulo,
                tipo = sesion.tipo,
                descripcion = sesion.descripcion,
                duracion = sesion.duracion,
                idsDeportistas = sesion.listaDeportistas.mapNotNull { it.id }.toSet()
            )
        }

        return ResponseEntity.ok(responseDtos)
    }

    // Puedes añadir más endpoints aquí (GET por ID, PUT para actualizar, DELETE, etc.)
}