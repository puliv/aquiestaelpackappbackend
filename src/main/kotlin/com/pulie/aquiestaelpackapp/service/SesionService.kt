package com.pulie.aquiestaelpackapp.service

import com.pulie.aquiestaelpackapp.dto.DeportistaResponseDTO
import com.pulie.aquiestaelpackapp.dto.SesionRequestDTO
import com.pulie.aquiestaelpackapp.dto.SesionResponseDTO
import com.pulie.aquiestaelpackapp.model.Sesion
import com.pulie.aquiestaelpackapp.repository.DeportistaRepository
import com.pulie.aquiestaelpackapp.repository.SesionRepository
import org.springframework.stereotype.Service

@Service
class SesionService(
    private val sesionRepository: SesionRepository,
    private val deportistaRepository: DeportistaRepository
) {
    fun crearSesion(dto: SesionRequestDTO): SesionResponseDTO {
        // Recupera los deportistas por ID
        val deportistas = deportistaRepository.findAllById(dto.asistentes)
        val sesion = Sesion(
            fecha = dto.fecha,
            cancha = dto.cancha,
            titulo = dto.titulo,
            tipo = dto.tipo,
            descripcion = dto.descripcion,
            duracion = dto.duracion,
            asistentes = deportistas.toMutableSet()
        )
        val guardada = sesionRepository.save(sesion)
        return SesionResponseDTO(
            id = guardada.id,
            fecha = guardada.fecha,
            cancha = guardada.cancha,
            titulo = guardada.titulo,
            tipo = guardada.tipo,
            descripcion = guardada.descripcion,
            duracion = guardada.duracion,
            asistentes = guardada.asistentes.map {
                DeportistaResponseDTO(
                    id = it.id,
                    nombre = it.nombre,
                    apellidoMaterno = it.apellidoMaterno,
                    apellidoPaterno = it.apellidoPaterno,
                    rut = it.rut,
                    dv = it.dv,
                    nivel = it.nivel,
                    equipo = it.equipo,
                    presente = it.presente,
                )
            }.toSet()
        )
    }
    fun obtenerTodasLasSesiones(): List<SesionResponseDTO> {
        return sesionRepository.findAll().map { sesion ->
            SesionResponseDTO(
                id = sesion.id,
                fecha = sesion.fecha,
                cancha = sesion.cancha,
                titulo = sesion.titulo,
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
    }

}
