package com.educe.proyecto.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // =========================
    // ENVÍO GENERAL DE EMAIL
    // =========================
    public void sendEmail(String to, String subject, String text) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("TU_CORREO@gmail.com");

        mailSender.send(message);
    }

    // =========================
    // RECUPERACIÓN DE CONTRASEÑA
    // =========================
    public void enviarRecuperacion(String to, String codigo) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("Código de recuperación de contraseña");
        message.setText("Tu código de recuperación es: " + codigo);

        message.setFrom("TU_CORREO@gmail.com");

        mailSender.send(message);
    }
}