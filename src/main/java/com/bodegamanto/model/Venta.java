package com.bodegamanto.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "ventas")
public class Venta {

    @Id
    private String id;

    @NotBlank
    private String productoId;

    private String productoNombre;

    @NotBlank
    private String clienteNombre;

    @Positive
    private int cantidad;

    private double precioUnitario;

    private double total;

    private LocalDateTime fecha = LocalDateTime.now();

    public Venta() {
    }

    // ---- Getters y setters ----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public String getProductoNombre() { return productoNombre; }
    public void setProductoNombre(String productoNombre) { this.productoNombre = productoNombre; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    /** Usado en las vistas JSP porque fmt:formatDate no soporta LocalDateTime directamente. */
    public String getFechaFormateada() {
        return fecha != null
                ? fecha.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yy"))
                : "";
    }
}
