package com.educe.proyecto.controller;

import com.educe.proyecto.config.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/programacion")
@CrossOrigin("*")
public class ProgramacionController {

    private final JwtUtil jwtUtil;

    public ProgramacionController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listarProgramaciones(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).body("Token no enviado");
        }

        String token = authHeader.substring(7);

        try {

            String username = jwtUtil.extractUsername(token);

            if (!jwtUtil.validateToken(token, username)) {
                return ResponseEntity.status(401).body("Token inválido");
            }

            return ResponseEntity.ok(
                    Map.of(
                            "mensaje", "Acceso permitido",
                            "usuario", username
                    )
            );

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Token inválido o expirado");
        }
    }
}