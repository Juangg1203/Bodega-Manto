package com.bodegamanto.controller.api;

import com.bodegamanto.service.CalculadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CalculadoraApiController {

    private final CalculadoraService calculadoraService;

    public CalculadoraApiController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    // GET /api/calculadora?productoId=xxx&area=85.5
    @GetMapping("/api/calculadora")
    public ResponseEntity<?> calcular(@RequestParam String productoId,
                                       @RequestParam double area) {
        try {
            CalculadoraService.ResultadoCalculo resultado = calculadoraService.calcular(productoId, area);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Map.of("error", "Producto no encontrado"));
        }
    }
}
