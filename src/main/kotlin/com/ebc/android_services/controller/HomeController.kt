package com.ebc.android_services.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
class HomeController {

    @GetMapping
    fun holaMundo( //Leeme variables de la URL,
        @RequestParam(required = false, defaultValue = "  ") nombre:String //Quiero que la variable funcione como parametro que viene atraves de la URL
    ) : String {

        if (nombre.isNotBlank()) {
            return "Hola $nombre mucho gusto!!"
        }
        return "¡Hola mundo desde Spring!"
    }


    @GetMapping("/otro_hola")
    fun holaMundo2() : String {
        return "¡Hola!, esta es una ruta distinta"
    }

}

