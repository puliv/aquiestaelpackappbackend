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
   // @Bean
//    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
//        http
//            // Desactiva CSRF (necesario para APIs REST sin sesiones)
//            .csrf { it.disable() }
//
//            // Configura las reglas de autorización
//            .authorizeHttpRequests { authorize ->
//                authorize
//                    .requestMatchers("/api/entrenadores/registrar").permitAll()
//                    .requestMatchers(HttpMethod.POST, "/api/entrenadores/login").permitAll()
//
//                    // ABRIR sesiones temporalmente
//                    .requestMatchers("/api/sesion**").permitAll()
//
//                    // Deportistas siguen protegidos
//                    .requestMatchers("/api/deportistas/**").authenticated()
//
//                    .anyRequest().authenticated()
//            }
//            // Habilita la autenticación básica (permite enviar usuario/contraseña en cada request)
//            .httpBasic { }
//
//        return http.build()
//    }

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .authorizeHttpRequests {
                it.anyRequest().permitAll()   // 🔥 PERMITE TODO
            }
            .httpBasic { }

        return http.build()
    }


    @Bean
    fun passwordEncoder(): PasswordEncoder {
        // BCrypt es el estándar seguro recomendado
        return BCryptPasswordEncoder()
    }
}