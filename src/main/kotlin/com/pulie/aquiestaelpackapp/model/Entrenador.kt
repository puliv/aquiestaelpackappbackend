package com.pulie.aquiestaelpackapp.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

//class Entrenador(
//    nombre: String,
//    apellidoMaterno: String,
//    apellidoPaterno: String,
//    rut: String,
//    dv: String,
//    email: String,
//    hashedPassword: String,
//    liga: String,
//    genero: String
//) {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    var id: Int? = null
//    var nombre: String = ""
//    var apellidoMaterno: String = ""
//    var apellidoPaterno: String = ""
//    var rut: String = ""
//    var dv: String = ""
//    var email: String = ""
//    var passwordHash: String = ""
//    var liga: String = ""
//    var genero: String = ""
//}

@Entity
class Entrenador(
    // 💡 HAZ QUE LOS PARÁMETROS SEAN PROPIEDADES (con 'var')
    var nombre: String,
    var apellidoMaterno: String,
    var apellidoPaterno: String,
    var rut: String,
    var dv: String,
    var email: String,
    // Renombrar a 'passwordHash' para que coincida con la propiedad de abajo
    val contrasena: String,
    var liga: String,
    var genero: String
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null
    var passwordHash: String = contrasena // Inicializa el campo con el valor del constructor
}
