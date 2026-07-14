package com.bodegamanto.controller;

import com.bodegamanto.model.Producto;
import com.bodegamanto.model.Venta;
import com.bodegamanto.repository.ProductoRepository;
import com.bodegamanto.repository.VentaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.NoSuchElementException;

@Controller
public class VentaController {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    public VentaController(VentaRepository ventaRepository, ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
    }

    @GetMapping("/admin/ventas")
    public String listar(Model model) {
        model.addAttribute("ventas", ventaRepository.findAllByOrderByFechaDesc());
        model.addAttribute("productos", productoRepository.findAll());
        return "ventas";
    }

    @PostMapping("/admin/ventas/guardar")
    public String guardar(@RequestParam String productoId,
                           @RequestParam String clienteNombre,
                           @RequestParam int cantidad) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));

        Venta venta = new Venta();
        venta.setProductoId(producto.getId());
        venta.setProductoNombre(producto.getNombre());
        venta.setClienteNombre(clienteNombre);
        venta.setCantidad(cantidad);
        venta.setPrecioUnitario(producto.getPrecio());
        venta.setTotal(producto.getPrecio() * cantidad);
        ventaRepository.save(venta);

        // Descuenta del inventario automáticamente
        producto.setStock(Math.max(0, producto.getStock() - cantidad));
        productoRepository.save(producto);

        return "redirect:/admin/ventas";
    }
}
