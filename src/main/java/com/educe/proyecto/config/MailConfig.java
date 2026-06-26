package com.educe.proyecto.config;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class MailConfig {

    @Bean
    public JavaMailSender javaMailSender() {

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        // ===== SMTP GMAIL =====
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);

        // 🔥 CAMBIA ESTO POR TUS DATOS
        mailSender.setUsername("TU_CORREO@gmail.com");
        mailSender.setPassword("TU_APP_PASSWORD");

        // ===== PROPIEDADES SMTP =====
        Properties props = mailSender.getJavaMailProperties();

        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }
}