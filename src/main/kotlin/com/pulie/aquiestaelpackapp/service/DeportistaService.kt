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

//        val deportistasSimulados = listOf(
//                DeportistaResponseDTO(1, "Pamela", "Faune", "Bustos", "155666451", "3", "A", "Anfetamina Roller Girls", false),
//                DeportistaResponseDTO(2, "Camila", "Rojas", "Muñoz", "178234567", "1", "B", "Hot Chili Girls", true),
//                DeportistaResponseDTO(3, "Valentina", "Pérez", "Lagos", "163456789", "9", "C", "Hysteria Derby Girls", false),
//                DeportistaResponseDTO(4, "Francisca", "Vega", "Soto", "194567890", "2", "A", "Canibales Dolls", true),
//                DeportistaResponseDTO(5, "Daniela", "Castro", "Mora", "152345678", "8", "B", "Anfetamina Roller Girls", false),
//                DeportistaResponseDTO(6, "Constanza", "Jiménez", "Riquelme", "171234567", "0", "C", "Hot Chili Girls", true),
//                DeportistaResponseDTO(7, "Isidora", "Gallardo", "Araya", "166789012", "5", "A", "Hysteria Derby Girls", false),
//                DeportistaResponseDTO(8, "Fernanda", "Reyes", "Contreras", "193456781", "1", "B", "Canibales Dolls", true),
//                DeportistaResponseDTO(9, "Javiera", "Pizarro", "Valdés", "154567893", "4", "C", "Anfetamina Roller Girls", false),
//                DeportistaResponseDTO(10, "Trinidad", "Cáceres", "Salinas", "185678902", "7", "A", "Hot Chili Girls", true),
//                DeportistaResponseDTO(11, "Antonia", "Morales", "Uribe", "161234890", "6", "B", "Hysteria Derby Girls", false),
//                DeportistaResponseDTO(12, "Catalina", "Bravo", "Fuentes", "172345601", "0", "C", "Canibales Dolls", true),
//                DeportistaResponseDTO(13, "Josefa", "Navarro", "Ramos", "184567812", "5", "A", "Anfetamina Roller Girls", false),
//                DeportistaResponseDTO(14, "María José", "Herrera", "Pinto", "193456723", "2", "B", "Hot Chili Girls", true),
//                DeportistaResponseDTO(15, "Sofía", "López", "Gutiérrez", "162345734", "9", "C", "Hysteria Derby Girls", false),
//                DeportistaResponseDTO(16, "Florencia", "Torres", "Vidal", "151234845", "8", "A", "Canibales Dolls", true),
//                DeportistaResponseDTO(17, "Paz", "Carrasco", "Méndez", "174567856", "7", "B", "Anfetamina Roller Girls", false),
//                DeportistaResponseDTO(18, "Rocío", "Silva", "Aguilar", "194567867", "3", "C", "Hot Chili Girls", true),
//                DeportistaResponseDTO(19, "Montserrat", "Figueroa", "Ibarra", "183456878", "1", "A", "Hysteria Derby Girls", false),
//                DeportistaResponseDTO(20, "Ignacia", "Campos", "Orellana", "175678889", "6", "B", "Canibales Dolls", true)
//        )
