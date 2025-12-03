package com.pulie.aquiestaelpackapp.service

import com.pulie.aquiestaelpackapp.dto.DeportistaResponseDTO
import com.pulie.aquiestaelpackapp.dto.SesionRequestDTO
import com.pulie.aquiestaelpackapp.dto.SesionResponseDTO
import com.pulie.aquiestaelpackapp.model.Sesion
import com.pulie.aquiestaelpackapp.repository.DeportistaRepository
import com.pulie.aquiestaelpackapp.repository.SesionRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service


@Service
class SesionService(
    private val sesionRepository: SesionRepository,
    private val deportistaRepository: DeportistaRepository
) {
    private fun mapToSesionResponseDTO(sesion: Sesion): SesionResponseDTO {
        return SesionResponseDTO(
            id = sesion.id,
            fecha = sesion.fecha,
            cancha = sesion.cancha,
            tipo = sesion.tipo,
            descripcion = sesion.descripcion,
            duracion = sesion.duracion,
            asistentes = sesion.asistentes.map {
                DeportistaResponseDTO(
                    id = it.id,
                    nombre = it.nombre,
                    apellidoMaterno = it.apellidoMaterno,
                    apellidoPaterno = it.apellidoPaterno,
                    rut = it.rut,
                    dv = it.dv,
                    nivel = it.nivel,
                    equipo = it.equipo,
                    presente = it.presente
                )
            }.toSet()
        )
    }

    fun crearSesion(dto: SesionRequestDTO): SesionResponseDTO {
        val deportistas = deportistaRepository.findAllById(dto.asistentes)
        val sesion = Sesion(
            fecha = dto.fecha,
            cancha = dto.cancha,
            tipo = dto.tipo,
            descripcion = dto.descripcion,
            duracion = dto.duracion,
            asistentes = deportistas.toMutableSet()
        )
        val guardada = sesionRepository.save(sesion)
        return mapToSesionResponseDTO(guardada)
    }

    fun obtenerTodasLasSesiones(): List<SesionResponseDTO> {
        return sesionRepository.findAll().map { sesion ->
            mapToSesionResponseDTO(sesion)
        }
    }

    fun obtenerSesionPorId(id: Int): SesionResponseDTO? {
        val sesion = sesionRepository.findByIdOrNull(id)
            ?: return null

        return mapToSesionResponseDTO(sesion)
    }
}
