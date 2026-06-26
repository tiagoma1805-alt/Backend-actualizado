package com.educe.proyecto.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.educe.proyecto.entity.Administrador;
import com.educe.proyecto.entity.PasswordResetToken;
import com.educe.proyecto.entity.Usuario;
import com.educe.proyecto.repository.AdministradorRepository;
import com.educe.proyecto.repository.PasswordResetTokenRepository;
import com.educe.proyecto.repository.UsuarioRepository;

@Service
public class PasswordResetService {

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AdministradorRepository administradorRepository;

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
            throw new RuntimeException("Error MD5", e);
        }
    }

    public String crearToken(String email) {
        // Buscar en administradores
        Optional<Administrador> adminOpt = administradorRepository.findByCorreo(email);
        if (adminOpt.isPresent()) {
            tokenRepository.deleteByEmail(email);
            String token = UUID.randomUUID().toString();
            LocalDateTime expiry = LocalDateTime.now().plusHours(1);
            PasswordResetToken resetToken = new PasswordResetToken(token, email, expiry);
            tokenRepository.save(resetToken);
            return token;
        }

        // Buscar en usuarios (aprendices)
        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(email);
        if (usuarioOpt.isPresent()) {
            tokenRepository.deleteByEmail(email);
            String token = UUID.randomUUID().toString();
            LocalDateTime expiry = LocalDateTime.now().plusHours(1);
            PasswordResetToken resetToken = new PasswordResetToken(token, email, expiry);
            tokenRepository.save(resetToken);
            return token;
        }

        return null;
    }

    public boolean resetPassword(String token, String nuevaPassword) {
        Optional<PasswordResetToken> opt = tokenRepository.findByToken(token);
        if (opt.isEmpty()) return false;
        PasswordResetToken resetToken = opt.get();
        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) return false;

        String email = resetToken.getEmail();

        // Intentar actualizar administrador
        Optional<Administrador> adminOpt = administradorRepository.findByCorreo(email);
        if (adminOpt.isPresent()) {
            Administrador admin = adminOpt.get();
            admin.setContrasena(md5(nuevaPassword));
            administradorRepository.save(admin);
            tokenRepository.delete(resetToken);
            return true;
        }

        // Intentar actualizar usuario
        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(email);
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            usuario.setPassword(md5(nuevaPassword));
            usuarioRepository.save(usuario);
            tokenRepository.delete(resetToken);
            return true;
        }

        return false;
    }
}