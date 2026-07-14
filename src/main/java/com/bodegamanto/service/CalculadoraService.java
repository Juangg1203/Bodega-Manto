package com.bodegamanto.service;

import com.bodegamanto.model.Producto;
import com.bodegamanto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class CalculadoraService {

    private final ProductoRepository productoRepository;

    public CalculadoraService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public ResultadoCalculo calcular(String productoId, double areaTecho) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));

        if (areaTecho <= 0) {
            throw new IllegalArgumentException("El área del techo debe ser mayor a 0");
        }

        double areaUtil = producto.getAreaUtil();
        int unidades = (int) Math.ceil(areaTecho / areaUtil);
        double areaCubierta = unidades * areaUtil;
        double desperdicio = areaCubierta - areaTecho;
        double costoEstimado = unidades * producto.getPrecio();

        return new ResultadoCalculo(producto.getNombre(), areaTecho, areaUtil,
                unidades, areaCubierta, desperdicio, costoEstimado);
    }

    public record ResultadoCalculo(
            String producto,
            double areaSolicitada,
            double areaUtilPorPieza,
            int unidadesNecesarias,
            double areaTotalCubierta,
            double desperdicio,
            double costoEstimado
    ) {}
}
