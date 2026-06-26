package com.educe.proyecto.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.educe.proyecto.config.JwtUtil;
import com.educe.proyecto.dto.LoginRequest;
import com.educe.proyecto.entity.Administrador;
import com.educe.proyecto.entity.Usuario;
import com.educe.proyecto.repository.AdministradorRepository;
import com.educe.proyecto.repository.UsuarioRepository;

@Service
public class Loginservice {

    private final AdministradorRepository administradorRepository;
    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;

    public Loginservice(
            AdministradorRepository administradorRepository,
            UsuarioRepository usuarioRepository,
            JwtUtil jwtUtil) {

        this.administradorRepository = administradorRepository;
        this.usuarioRepository = usuarioRepository;
        this.jwtUtil = jwtUtil;
    }

    private String md5(String input) {

        try {

            MessageDigest md = MessageDigest.getInstance("MD5");

            byte[] digest = md.digest(input.getBytes());

            StringBuilder sb = new StringBuilder();

            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, Object> login(LoginRequest request) {

        Map<String, Object> response = new HashMap<>();

        if (request == null
                || request.getCorreo() == null
                || request.getContrasena() == null) {

            response.put("success", false);
            response.put("mensaje", "Datos inválidos");

            return response;
        }

        String correo = request.getCorreo().trim().toLowerCase();

        Optional<Usuario> userOpt = usuarioRepository.findByCorreo(correo);

        if (userOpt.isPresent()) {

            Usuario user = userOpt.get();

            // TEMPORALMENTE COMPARAR TEXTO PLANO
            if (user.getPassword()
                    .equals(request.getContrasena())) {

                String token = jwtUtil.generateToken(user.getCorreo());

                response.put("success", true);
                response.put("token", token);
                response.put("rol", "aprendiz");
                response.put("id", user.getId());
                response.put("nombre", user.getNombre());
                response.put("correo", user.getCorreo());

                return response;
            }
        }

        Optional<Administrador> adminOpt = administradorRepository.findByCorreo(correo);

        if (adminOpt.isPresent()) {

            Administrador admin = adminOpt.get();

            String passwordHash = md5(request.getContrasena());

            if (admin.getContrasena()
                    .equals(passwordHash)) {

                String token = jwtUtil.generateToken(admin.getCorreo());

                response.put("success", true);
                response.put("token", token);
                response.put("rol", "administrador");
                response.put("id", admin.getIdAdministrador());
                response.put("nombre", admin.getNombre());
                response.put("correo", admin.getCorreo());

                return response;
            }
        }

        response.put("success", false);
        response.put("mensaje", "Credenciales incorrectas");

        return response;
    }
}