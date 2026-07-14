package com.bodegamanto.controller;

import com.bodegamanto.model.Rol;
import com.bodegamanto.model.Usuario;
import com.bodegamanto.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // resuelve a /WEB-INF/views/login.jsp
    }

    @GetMapping("/")
    public String raiz() {
        return "redirect:/dashboard";
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute("usuario") Usuario usuario,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            return "registro";
        }
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            model.addAttribute("errorCorreo", "Ese correo ya está registrado.");
            return "registro";
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setRol(Rol.CLIENTE); // el auto-registro siempre crea clientes, nunca admin
        usuarioRepository.save(usuario);
        return "redirect:/login?registrado=true";
    }
}
