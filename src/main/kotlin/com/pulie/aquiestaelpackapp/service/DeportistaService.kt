package com.pulie.aquiestaelpackapp.service
import com.pulie.aquiestaelpackapp.dto.DeportistaResponseDTO
import com.pulie.aquiestaelpackapp.repository.DeportistaRepository
import org.springframework.stereotype.Service

@Service
class DeportistaService(
    private val deportistaRepository: DeportistaRepository
) {
    /**
     * Obtiene la lista de deportistas desde la base de datos y la mapea a DTOs.
     * Esta función reemplaza los datos simulados por la consulta real a la BD.
     */
    fun obtenerDeportistas(): List<DeportistaResponseDTO> {
        // 1. Obtener todos los deportistas de la base de datos
        val deportistas = deportistaRepository.findAll()

        // 2. Mapear la lista de entidades (Deportista) a la lista de DTOs (DeportistaResponseDTO)
        return deportistas.map { deportista ->
            DeportistaResponseDTO(
                id = deportista.id,
                nombre = deportista.nombre,
                apellidoMaterno = deportista.apellidoMaterno,
                apellidoPaterno = deportista.apellidoPaterno,
                rut = deportista.rut,
                dv = deportista.dv,
                nivel = deportista.nivel,
                equipo = deportista.equipo,
                presente = deportista.presente
            )
        }
    }
}
