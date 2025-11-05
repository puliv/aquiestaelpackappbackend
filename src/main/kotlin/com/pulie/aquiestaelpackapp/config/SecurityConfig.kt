package com.pulie.aquiestaelpackapp.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {

    // 1. Configuración de la cadena de filtros de seguridad
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            // Desactiva CSRF (necesario para APIs REST sin sesiones)
            .csrf { it.disable() }

            // Configura las reglas de autorización
            .authorizeHttpRequests { authorize ->
                authorize
                    // ✨ PERMITIR ACCESO: Hacer público el endpoint de registro
                    .requestMatchers("/api/entrenadores/registrar").permitAll()

                    // ✨ NUEVO: PERMITIR ACCESO: Hacer público el endpoint de deportistas
                    .requestMatchers("/api/deportistas").permitAll()

                    // Bloquear cualquier otra solicitud (requiere autenticación)
                    .anyRequest().authenticated()
            }

            // Puedes eliminar la configuración de formulario de login si usas REST puro
            .httpBasic { } // Opcional: para autenticación básica

        return http.build()
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        // ✨ BCrypt es el estándar seguro recomendado
        return BCryptPasswordEncoder()
    }
}