package com.bodegamanto.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "productos")
public class Producto {

    @Id
    private String id;

    @NotBlank
    private String nombre;

    private CategoriaProducto categoria;

    /** Marca / proveedor: Sika, Texsa, Isover Saint-Gobain, EDIL, IPA, Kraft 80, propia, etc. */
    private String marca;

    // --- Medidas nominales (las que trae de fábrica) ---
    private double largoNominal;
    private double anchoNominal;

    // --- Medidas útiles reales (ya descontando el traslape / barrigas) ---
    // Estas son las que usa la calculadora de área.
    private double largoUtil;
    private double anchoUtil;
    private double areaUtil; // largoUtil * anchoUtil, precalculado

    @PositiveOrZero
    private double precio;

    @PositiveOrZero
    private int stock;

    private int stockMinimo = 20;

    private String imagenUrl;

    private String descripcion;

    public Producto() {
    }

    public Producto(String nombre, CategoriaProducto categoria, String marca,
                     double largoNominal, double anchoNominal,
                     double largoUtil, double anchoUtil,
                     double precio, int stock, String imagenUrl) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.largoNominal = largoNominal;
        this.anchoNominal = anchoNominal;
        this.largoUtil = largoUtil;
        this.anchoUtil = anchoUtil;
        this.areaUtil = largoUtil * anchoUtil;
        this.precio = precio;
        this.stock = stock;
        this.imagenUrl = imagenUrl;
    }

    public boolean isBajoStock() {
        return stock <= stockMinimo;
    }

    // ---- Getters y setters ----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getLargoNominal() { return largoNominal; }
    public void setLargoNominal(double largoNominal) { this.largoNominal = largoNominal; }

    public double getAnchoNominal() { return anchoNominal; }
    public void setAnchoNominal(double anchoNominal) { this.anchoNominal = anchoNominal; }

    public double getLargoUtil() { return largoUtil; }
    public void setLargoUtil(double largoUtil) { this.largoUtil = largoUtil; recalcularArea(); }

    public double getAnchoUtil() { return anchoUtil; }
    public void setAnchoUtil(double anchoUtil) { this.anchoUtil = anchoUtil; recalcularArea(); }

    public double getAreaUtil() { return areaUtil; }
    public void setAreaUtil(double areaUtil) { this.areaUtil = areaUtil; }

    private void recalcularArea() { this.areaUtil = this.largoUtil * this.anchoUtil; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
