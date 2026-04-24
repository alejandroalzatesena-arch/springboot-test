package com.alzate.demo.controller;

// Estos son los imports que te faltaban:
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/saludo") // Es buena práctica poner el "/" al inicio
    public String saludo() {
        return "Hola Alejandro, bienvenido a este mundo de arquitectura de software";
    }

    @GetMapping("saludame")
public String saludo2(@RequestParam(value="nombre", defaultValue = "Bienvenid@") String nombre) {
    return "Hola " + nombre + " Este es nuestro primer ejemplo con SpringBoot";
}
}