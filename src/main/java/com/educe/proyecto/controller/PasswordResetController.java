package com.educe.proyecto.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educe.proyecto.service.PasswordResetService;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PasswordResetController {

    @Autowired
    private PasswordResetService passwordResetService;

    @PostMapping("/recuperar")
    public ResponseEntity<?> solicitarRecuperacion(@RequestBody Map<String, String> request) {
        String email = request.get("correo");
        String token = passwordResetService.crearToken(email);
        if (token == null) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Correo no registrado"));
        }
        String resetLink = "http://localhost:5173/restablecer?token=" + token;
        System.out.println("===== ENLACE DE RESTABLECIMIENTO (simulado) =====");
        System.out.println(resetLink);
        System.out.println("================================================");
        return ResponseEntity.ok(Map.of("mensaje", "Revisa la consola del servidor para el enlace de recuperación"));
    }

    @PostMapping("/restablecer")
    public ResponseEntity<?> restablecer(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        String nuevaPassword = request.get("nuevaPassword");
        boolean ok = passwordResetService.resetPassword(token, nuevaPassword);
        if (ok) {
            return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada correctamente"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Token inválido o expirado"));
        }
    }
}