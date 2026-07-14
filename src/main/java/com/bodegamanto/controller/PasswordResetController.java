package com.bodegamanto.controller;

import com.bodegamanto.model.Usuario;
import com.bodegamanto.repository.UsuarioRepository;
import com.bodegamanto.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Controller
public class PasswordResetController {

    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.base-url}")
    private String baseUrl;

    public PasswordResetController(UsuarioRepository usuarioRepository,
                                    EmailService emailService,
                                    PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordForm() {
        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPasswordEnviar(@RequestParam String correo, Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(correo);

        // Por seguridad, siempre mostramos el mismo mensaje exista o no el correo
        // (así no se puede usar este formulario para averiguar qué correos están registrados)
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            String token = UUID.randomUUID().toString();
            usuario.setResetToken(token);
            usuario.setResetTokenExpiracion(LocalDateTime.now().plusHours(1));
            usuarioRepository.save(usuario);

            String link = baseUrl + "/reset-password?token=" + token;
            emailService.enviarCorreoRecuperacion(usuario.getCorreo(), link);
        }

        model.addAttribute("mensaje", "Si el correo existe en nuestro sistema, te enviamos un enlace de recuperación.");
        return "forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetPasswordForm(@RequestParam String token, Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByResetToken(token);

        if (usuarioOpt.isEmpty() || usuarioOpt.get().getResetTokenExpiracion().isBefore(LocalDateTime.now())) {
            model.addAttribute("tokenInvalido", true);
            return "reset-password";
        }

        model.addAttribute("token", token);
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPasswordGuardar(@RequestParam String token,
                                        @RequestParam String password,
                                        Model model) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByResetToken(token);

        if (usuarioOpt.isEmpty() || usuarioOpt.get().getResetTokenExpiracion().isBefore(LocalDateTime.now())) {
            model.addAttribute("tokenInvalido", true);
            return "reset-password";
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setResetToken(null);
        usuario.setResetTokenExpiracion(null);
        usuarioRepository.save(usuario);

        return "redirect:/login?passwordActualizada=true";
    }
}
