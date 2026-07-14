package com.bodegamanto.controller;

import com.bodegamanto.model.Usuario;
import com.bodegamanto.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@Controller
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/admin/usuarios")
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "usuarios";
    }

    @GetMapping("/admin/usuarios/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("esNuevo", true);
        return "usuario-form";
    }

    @GetMapping("/admin/usuarios/editar/{id}")
    public String formularioEditar(@PathVariable String id, Model model) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
        usuario.setPassword(""); // nunca se muestra el hash en el formulario
        model.addAttribute("usuario", usuario);
        model.addAttribute("esNuevo", false);
        return "usuario-form";
    }

    @PostMapping("/admin/usuarios/guardar")
    public String guardar(@Valid @ModelAttribute("usuario") Usuario usuarioForm,
                           BindingResult result,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("esNuevo", usuarioForm.getId() == null);
            return "usuario-form";
        }

        if (usuarioForm.getId() == null) {
            // usuario nuevo: la contraseña es obligatoria
            usuarioForm.setPassword(passwordEncoder.encode(usuarioForm.getPassword()));
        } else {
            // edición: si dejó la contraseña en blanco, conserva la anterior
            Usuario existente = usuarioRepository.findById(usuarioForm.getId())
                    .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
            if (usuarioForm.getPassword() == null || usuarioForm.getPassword().isBlank()) {
                usuarioForm.setPassword(existente.getPassword());
            } else {
                usuarioForm.setPassword(passwordEncoder.encode(usuarioForm.getPassword()));
            }
        }

        usuarioRepository.save(usuarioForm);
        return "redirect:/admin/usuarios";
    }

    @GetMapping("/admin/usuarios/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        usuarioRepository.deleteById(id);
        return "redirect:/admin/usuarios";
    }
}
