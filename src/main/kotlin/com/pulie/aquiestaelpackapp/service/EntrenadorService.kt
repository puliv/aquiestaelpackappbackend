package com.pulie.aquiestaelpackapp.service

import com.pulie.aquiestaelpackapp.dto.EntrenadorRegistroDTO
import com.pulie.aquiestaelpackapp.dto.EntrenadorResponseDTO
import com.pulie.aquiestaelpackapp.dto.LoginDTO
import com.pulie.aquiestaelpackapp.model.Entrenador
import com.pulie.aquiestaelpackapp.repository.EntrenadorRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import org.springframework.http.HttpStatus
import kotlin.Int

@Service
class EntrenadorService(
    private val entrenadorRepository: EntrenadorRepository,
    private val passwordEncoder: PasswordEncoder
) {

    /**
     * Registra un nuevo entrenador, hashea la contraseña y la guarda en la base de datos.
     */
    fun registrarEntrenador(dto: EntrenadorRegistroDTO): EntrenadorResponseDTO {
        // 1. Verificar si el email ya existe
        if (entrenadorRepository.findByEmail(dto.email) != null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está registrado.")
        }

        // 2. Crear y hashear la contraseña
        val passwordHash = passwordEncoder.encode(dto.contrasena)

        // 3. Crear la entidad
        val nuevoEntrenador = Entrenador(
            nombre = dto.nombre,
            apellidoMaterno = dto.apellidoMaterno,
            apellidoPaterno = dto.apellidoPaterno,
            rut = dto.rut,
            dv = dto.dv,
            email = dto.email,
            contrasena = passwordHash,
            liga = dto.liga,
            genero = dto.genero
        )

        // 4. Guardar en la base de datos
        val entrenadorGuardado = entrenadorRepository.save(nuevoEntrenador)

        // 5. Mapear y devolver DTO de respuesta
        return EntrenadorResponseDTO(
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
    }

    /**
     * Procesa la solicitud de login.
     * 1. Busca el entrenador por email.
     * 2. Verifica la contraseña.
     * 3. Devuelve los datos del entrenador o lanza una excepción.
     */
    fun loginEntrenador(dto: LoginDTO): EntrenadorResponseDTO {
        // 1. Buscar entrenador por email
        val entrenador = entrenadorRepository.findByEmail(dto.email)
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas: Email o contraseña incorrectos.")

        // 2. Verificar la contraseña hasheada
        val esContrasenaValida = passwordEncoder.matches(dto.contrasena, entrenador.passwordHash)

        if (!esContrasenaValida) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas: Email o contraseña incorrectos.")
        }

        // 3. Login exitoso: Devolver DTO
        return EntrenadorResponseDTO(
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
    }

    // Método de utilidad para obtener entrenador por ID
    fun obtenerEntrenadorPorId(id: Int): Entrenador {
        return entrenadorRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Entrenador no encontrado con ID: $id")
        }
    }
}