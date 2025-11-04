package com.pulie.aquiestaelpackapp.service

import com.pulie.aquiestaelpackapp.model.Entrenador
import com.pulie.aquiestaelpackapp.repository.EntrenadorRepository
import org.springframework.stereotype.Service
import com.pulie.aquiestaelpackapp.dto.EntrenadorRegistroDTO
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.transaction.annotation.Transactional


@Service
class EntrenadorService(
    private val entrenadorRepository: EntrenadorRepository,
    private val passwordEncoder: PasswordEncoder
) {

    @Transactional
    fun registrarEntrenador(dto: EntrenadorRegistroDTO): Entrenador {
        if (entrenadorRepository.findByRutAndDv(dto.rut, dto.dv) != null) {
            throw IllegalArgumentException("Entrenador ya está registrado.")
        }
        val hashedPassword = passwordEncoder.encode(dto.contrasena)
        val nuevoEntrenador = Entrenador(
            nombre = dto.nombre,
            apellidoMaterno = dto.apellidoMaterno,
            apellidoPaterno = dto.apellidoPaterno,
            rut = dto.rut,
            dv = dto.dv,
            email = dto.email,
            contrasena = hashedPassword,
            liga = dto.liga,
            genero = dto.genero
        )
        return entrenadorRepository.save(nuevoEntrenador)
    }
}