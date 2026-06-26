package com.educe.proyecto.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.educe.proyecto.entity.Usuario;
import com.educe.proyecto.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // =========================
    // REGISTRO DE USUARIO
    // =========================
    public Usuario registrarUsuario(Usuario usuario) {

        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword()));

        return usuarioRepository.save(usuario);
    }

    // =========================
    // LOGIN
    // =========================
    public Usuario login(String correo, String password) {

        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(correo);

        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }

        Usuario usuario = usuarioOpt.get();

        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return usuario;
    }

    // =========================
    // OBTENER DATOS USUARIO
    // =========================
    public Usuario obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no existe"));
    }

    // =========================
    // MAPEO SIMPLE (USANDO GETTERS YA CORREGIDOS)
    // =========================
    public String obtenerNombreCompleto(Usuario usuario) {
        return usuario.getNombre() ;
    }

    public String obtenerCorreo(Usuario usuario) {
        return usuario.getEmail();
    }
}