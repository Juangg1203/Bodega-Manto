package com.bodegamanto.controller;

import com.bodegamanto.model.Producto;
import com.bodegamanto.repository.ProductoRepository;
import com.bodegamanto.service.ExcelExportService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final ExcelExportService excelExportService;

    public ProductoController(ProductoRepository productoRepository, ExcelExportService excelExportService) {
        this.productoRepository = productoRepository;
        this.excelExportService = excelExportService;
    }

    @GetMapping("/productos")
    public String listar(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "productos";
    }

    @GetMapping("/admin/productos/exportar")
    @ResponseBody
    public ResponseEntity<byte[]> exportarExcel() throws IOException {
        byte[] excel = excelExportService.generarExcelInventario(productoRepository.findAll());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDispositionFormData("attachment", "inventario-bodega-manto.xlsx");

        return ResponseEntity.ok().headers(headers).body(excel);
    }

    // ---- Los siguientes 3 endpoints están protegidos por /admin/** en SecurityConfig ----

    @GetMapping("/admin/productos/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "producto-form";
    }

    @GetMapping("/admin/productos/editar/{id}")
    public String formularioEditar(@PathVariable String id, Model model) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new java.util.NoSuchElementException("Producto no encontrado"));
        model.addAttribute("producto", producto);
        return "producto-form";
    }

    @PostMapping("/admin/productos/guardar")
    public String guardar(@Valid @ModelAttribute("producto") Producto producto,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "producto-form";
        }
        productoRepository.save(producto);
        return "redirect:/productos";
    }

    @GetMapping("/admin/productos/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        productoRepository.deleteById(id);
        return "redirect:/productos";
    }
}
