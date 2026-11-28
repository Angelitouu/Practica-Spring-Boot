package com.productos.peluchilandia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class saludoController {

    @GetMapping("/saludo")
    public String info() {
        return "saludo";
    }
}