package com.educe.proyecto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educe.proyecto.entity.Usuario;
import com.educe.proyecto.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public Usuario register(@RequestBody Usuario usuario) {

        System.out.println("ENTRÓ AL REGISTER");
        System.out.println("Correo: " + usuario.getCorreo());

        return authService.registrarUsuario(usuario);
    }
}