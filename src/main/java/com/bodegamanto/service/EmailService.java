package com.bodegamanto.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String remitente;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarCorreoRecuperacion(String destinatario, String link) {
        if (remitente == null || remitente.isBlank()) {
            log.info("Correo no configurado — no se envió el email de recuperación. Link: {}", link);
            return;
        }
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(remitente);
            mensaje.setTo(destinatario);
            mensaje.setSubject("Recupera tu contraseña — La Bodega del Manto");
            mensaje.setText(
                    "Recibimos una solicitud para restablecer tu contraseña.\n\n" +
                    "Haz clic en el siguiente enlace (válido por 1 hora):\n" + link + "\n\n" +
                    "Si tú no solicitaste esto, ignora este correo."
            );
            mailSender.send(mensaje);
        } catch (Exception e) {
            log.warn("No se pudo enviar el correo de recuperación: {}", e.getMessage());
        }
    }
}
