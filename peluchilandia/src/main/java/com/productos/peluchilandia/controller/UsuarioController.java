package com.productos.peluchilandia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.productos.peluchilandia.model.Usuarios;

@Controller
public class UsuarioController {

    @GetMapping(path="/gestionUsuarios")
    public String gestionUsuarios(Model modelo) {

        Usuarios usuario = new Usuarios(
                1,
                2,
                1,
                "Luis Teran",
                "1714032587",
                "lteran@gmail.com",
                "lteran"
        );

        modelo.addAttribute("usuario", usuario);

        return "gestionUsuarios";
    }
}