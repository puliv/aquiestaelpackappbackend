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

@Service
class EntrenadorService(
    private val entrenadorRepository: EntrenadorRepository,
    private val passwordEncoder: PasswordEncoder
) {

    //Registra un nuevo entrenador, hashea la contraseña y la guarda en la base de datos.
    fun registrarEntrenador(dto: EntrenadorRegistroDTO): EntrenadorResponseDTO {
        if (entrenadorRepository.findByEmail(dto.email) != null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está registrado.")
        }
        val passwordHash = passwordEncoder.encode(dto.contrasena)

        val nuevoEntrenador = Entrenador(
            nombre = dto.nombre,
            apellidoMaterno = dto.apellidoMaterno,
            rut = dto.rut,
            dv = dto.dv,
            email = dto.email,
            contrasena = passwordHash,
            liga = dto.liga,
            genero = dto.genero
        )

        val entrenadorGuardado = entrenadorRepository.save(nuevoEntrenador)

        return EntrenadorResponseDTO(
            id = entrenadorGuardado.id,
            nombre = entrenadorGuardado.nombre,
            apellidoMaterno = entrenadorGuardado.apellidoMaterno,
            rut = entrenadorGuardado.rut,
            dv = entrenadorGuardado.dv,
            email = entrenadorGuardado.email,
            liga = entrenadorGuardado.liga,
            genero = entrenadorGuardado.genero
        )
    }

    fun loginEntrenador(dto: LoginDTO): EntrenadorResponseDTO {
        val entrenador = entrenadorRepository.findByEmail(dto.email)
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas: Email o contraseña incorrectos.")
        val esContrasenaValida = passwordEncoder.matches(dto.contrasena, entrenador.passwordHash)
        if (!esContrasenaValida) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas: Email o contraseña incorrectos.")
        }

        return EntrenadorResponseDTO(
            id = entrenador.id,
            nombre = entrenador.nombre,
            apellidoMaterno = entrenador.apellidoMaterno,
            rut = entrenador.rut,
            dv = entrenador.dv,
            email = entrenador.email,
            liga = entrenador.liga,
            genero = entrenador.genero
        )
    }
}