package com.bodegamanto.controller;

import com.bodegamanto.model.Asesoria;
import com.bodegamanto.model.Usuario;
import com.bodegamanto.repository.AsesoriaRepository;
import com.bodegamanto.repository.UsuarioRepository;
import com.bodegamanto.service.TelegramNotificationService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/asesorias")
public class AsesoriaController {

    private final AsesoriaRepository asesoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TelegramNotificationService telegramNotificationService;

    public AsesoriaController(AsesoriaRepository asesoriaRepository,
                               UsuarioRepository usuarioRepository,
                               TelegramNotificationService telegramNotificationService) {
        this.asesoriaRepository = asesoriaRepository;
        this.usuarioRepository = usuarioRepository;
        this.telegramNotificationService = telegramNotificationService;
    }

    @GetMapping
    public String listar(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        boolean esAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("asesorias", esAdmin
                ? asesoriaRepository.findAll()
                : asesoriaRepository.findByUsuarioId(userDetails.getUsername()));
        model.addAttribute("nuevaAsesoria", new Asesoria());
        return "asesorias";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("nuevaAsesoria") Asesoria asesoria,
                           BindingResult result,
                           @AuthenticationPrincipal UserDetails userDetails) {
        if (result.hasErrors()) {
            return "asesorias";
        }
        asesoria.setUsuarioId(userDetails.getUsername());
        asesoria.setUsuarioNombre(userDetails.getUsername());
        asesoriaRepository.save(asesoria);

        telegramNotificationService.notificarNuevaAsesoria(asesoria);

        return "redirect:/asesorias";
    }

    // Solo ADMIN (protegido también por SecurityConfig via /asesorias/** -> ADMIN, CLIENTE,
    // pero aquí se valida explícito porque un CLIENTE no debería poder cambiar estados)
    @PostMapping("/estado/{id}")
    public String cambiarEstado(@PathVariable String id,
                                 @RequestParam Asesoria.EstadoAsesoria estado,
                                 @RequestParam(required = false) String respuestaAdmin,
                                 @AuthenticationPrincipal UserDetails userDetails) {
        boolean esAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!esAdmin) {
            return "redirect:/asesorias";
        }

        Asesoria asesoria = asesoriaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Asesoría no encontrada"));
        asesoria.setEstado(estado);
        if (respuestaAdmin != null && !respuestaAdmin.isBlank()) {
            asesoria.setRespuestaAdmin(respuestaAdmin);
        }
        asesoriaRepository.save(asesoria);

        telegramNotificationService.notificarCambioEstado(asesoria);

        // Además del aviso al chat general del negocio, si el cliente configuró
        // su propio chat_id de Telegram, se le notifica directamente a él.
        // Nota: usuarioId almacena el correo (username de Spring Security), no el _id de Mongo.
        usuarioRepository.findByCorreo(asesoria.getUsuarioId())
                .ifPresent(cliente -> telegramNotificationService
                        .notificarClientePorSuChat(asesoria, cliente.getTelegramChatId()));

        return "redirect:/asesorias";
    }
}
