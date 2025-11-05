package com.pulie.aquiestaelpackapp.service

import com.pulie.aquiestaelpackapp.dto.SesionRegistroDTO
import com.pulie.aquiestaelpackapp.model.Sesion
import com.pulie.aquiestaelpackapp.repository.DeportistaRepository
import com.pulie.aquiestaelpackapp.repository.SesionRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.data.repository.findByIdOrNull // Util para buscar por ID
import java.time.ZoneId
import java.time.LocalDateTime

@Service
class SesionService(
    private val sesionRepository: SesionRepository,
    private val deportistaRepository: DeportistaRepository
) {
    /**
     * Registra una nueva Sesión de Entrenamiento y asocia a los deportistas por sus IDs.
     * @param dto El objeto de transferencia de datos con la información de la sesión.
     * @return La Sesion guardada.
     */
    @Transactional
    fun crearSesion(dto: SesionRegistroDTO): Sesion {
        // 1. Verificar y obtener los objetos Deportista
        val deportistas = dto.idsDeportistas.map { id ->
            deportistaRepository.findByIdOrNull(id)
                ?: throw IllegalArgumentException("Deportista con ID $id no encontrado.")
        }.toMutableSet()

        // 2. Crear el objeto Sesion
        val nuevaSesion = Sesion(
            // El DTO usa Instant, la entidad usa LocalDateTime. Convertimos usando la zona por defecto.
            fecha = LocalDateTime.ofInstant(dto.fecha, ZoneId.systemDefault()),
            cancha = dto.cancha,
            titulo = dto.titulo,
            tipo = dto.tipo,
            descripcion = dto.descripcion,
            duracion = dto.duracion
        )

        // 3. Establecer la relación Many-to-Many
        // CORRECCIÓN: Se usa 'asistentes' para coincidir con el nombre de la propiedad en Sesion.kt
        nuevaSesion.asistentes = deportistas

        // 4. Guardar la Sesión y las relaciones en la base de datos
        return sesionRepository.save(nuevaSesion)
    }

    /**
     * Obtiene una sesión por su ID.
     */
    fun obtenerSesionPorId(id: Int): Sesion {
        return sesionRepository.findByIdOrNull(id)
            ?: throw NoSuchElementException("Sesión con ID $id no encontrada.")
    }

    /**
     * Obtiene todas las sesiones registradas.
     */
    fun obtenerTodasLasSesiones(): List<Sesion> {
        return sesionRepository.findAll()
    }
}