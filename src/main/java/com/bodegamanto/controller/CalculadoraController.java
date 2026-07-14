package com.bodegamanto.controller;

import com.bodegamanto.repository.ProductoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CalculadoraController {

    private final ProductoRepository productoRepository;

    public CalculadoraController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping("/calculadora")
    public String calculadora(Model model) {
        // se listan los productos tipo teja/manto para que el usuario elija
        model.addAttribute("productos", productoRepository.findAll());
        return "calculadora";
    }
}
