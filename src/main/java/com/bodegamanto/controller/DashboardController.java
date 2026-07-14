package com.bodegamanto.controller;

import com.bodegamanto.model.Asesoria;
import com.bodegamanto.model.Venta;
import com.bodegamanto.repository.AsesoriaRepository;
import com.bodegamanto.repository.ProductoRepository;
import com.bodegamanto.repository.VentaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;

@Controller
public class DashboardController {

    private final ProductoRepository productoRepository;
    private final AsesoriaRepository asesoriaRepository;
    private final VentaRepository ventaRepository;

    public DashboardController(ProductoRepository productoRepository,
                                AsesoriaRepository asesoriaRepository,
                                VentaRepository ventaRepository) {
        this.productoRepository = productoRepository;
        this.asesoriaRepository = asesoriaRepository;
        this.ventaRepository = ventaRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProductos", productoRepository.count());
        model.addAttribute("productosBajoStock", productoRepository.findByStockLessThanEqual(20));
        model.addAttribute("asesoriasPendientes",
                asesoriaRepository.findByEstado(Asesoria.EstadoAsesoria.PENDIENTE));

        // ---- Ventas de los últimos 6 meses, agrupadas por mes (para la gráfica) ----
        LocalDateTime hace6Meses = LocalDateTime.now().minusMonths(6).withDayOfMonth(1);
        List<Venta> ventasRecientes = ventaRepository.findByFechaAfterOrderByFechaDesc(hace6Meses);

        // Se arma un mapa ordenado mes->total, incluyendo meses sin ventas (en 0)
        LinkedHashMap<String, Double> ventasPorMes = new LinkedHashMap<>();
        DateTimeFormatter formatoMes = DateTimeFormatter.ofPattern("MMM");
        LocalDateTime cursor = hace6Meses;
        for (int i = 0; i < 6; i++) {
            String etiqueta = capitalizar(cursor.getMonth().getDisplayName(TextStyle.SHORT, new Locale("es")));
            ventasPorMes.put(etiqueta, 0.0);
            cursor = cursor.plusMonths(1);
        }
        for (Venta v : ventasRecientes) {
            String etiqueta = capitalizar(v.getFecha().getMonth().getDisplayName(TextStyle.SHORT, new Locale("es")));
            ventasPorMes.merge(etiqueta, v.getTotal(), Double::sum);
        }

        double totalMesActual = ventasRecientes.stream()
                .filter(v -> v.getFecha().getMonth() == LocalDateTime.now().getMonth())
                .mapToDouble(Venta::getTotal)
                .sum();

        model.addAttribute("ventasMesActual", totalMesActual);
        model.addAttribute("ventasMesesLabels", ventasPorMes.keySet());
        model.addAttribute("ventasMesesValores", ventasPorMes.values());

        return "dashboard";
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}
