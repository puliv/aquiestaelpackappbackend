package com.pulie.aquiestaelpackapp.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class Entrenador {
    @GetMapping("/")
    fun hola(): String{
        return "hola mundo en springboot con kotlin "
    }
}