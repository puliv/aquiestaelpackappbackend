package com.pulie.aquiestaelpackapp.config
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.web.SecurityFilterChain
import org.springframework.http.HttpMethod // Importación necesaria para HttpMethod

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
                    // 1. PERMITIR ACCESO (PÚBLICO): Registro y Login
                    .requestMatchers("/api/entrenadores/registrar").permitAll()
                    // Asumiendo que existe un endpoint de login (POST es más seguro)
                    .requestMatchers(HttpMethod.POST, "/api/entrenadores/login").permitAll()


                    // 2. PROTEGER ACCESO (AUTENTICADO): Todos los endpoints de datos

                    // Proteger Deportistas: /api/deportistas y subrutas (ej: /api/deportistas/deportistas)
                    // Nota: Si usas el subpath /deportistas/deportistas, debes usar **
                    .requestMatchers("/api/deportistas/**").authenticated()

                    // Proteger Sesiones: /api/sesiones y subrutas
                    .requestMatchers("/api/sesiones/**").authenticated()

                    // 3. Bloquear cualquier otra solicitud por defecto
                    .anyRequest().authenticated()
            }

            // Habilita la autenticación básica (permite enviar usuario/contraseña en cada request)
            .httpBasic { }

        return http.build()
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        // BCrypt es el estándar seguro recomendado
        return BCryptPasswordEncoder()
    }
}