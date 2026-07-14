package com.bodegamanto.config;

import com.bodegamanto.model.*;
import com.bodegamanto.repository.ProductoRepository;
import com.bodegamanto.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UsuarioRepository usuarioRepository,
                       ProductoRepository productoRepository,
                       PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        crearUsuariosBase();
        crearProductosBase();
    }

    private void crearUsuariosBase() {
        if (!usuarioRepository.existsByCorreo("admin@bodegamanto.com")) {
            Usuario admin = new Usuario("Administrador", "admin@bodegamanto.com",
                    passwordEncoder.encode("Bodega2026*"), Rol.ADMIN);
            usuarioRepository.save(admin);
        }
        if (!usuarioRepository.existsByCorreo("cliente@demo.com")) {
            Usuario cliente = new Usuario("Cliente Demo", "cliente@demo.com",
                    passwordEncoder.encode("Cliente2026*"), Rol.CLIENTE);
            usuarioRepository.save(cliente);
        }
        if (!usuarioRepository.existsByCorreo("usuario@demo.com")) {
            Usuario usuario = new Usuario("Usuario Demo", "usuario@demo.com",
                    passwordEncoder.encode("Usuario2026*"), Rol.USUARIO);
            usuarioRepository.save(usuario);
        }
    }

    private void crearProductosBase() {
        if (productoRepository.count() > 0) return; // ya hay datos, no duplicar

        productoRepository.save(new Producto(
                "Teja Colonial / Terracota — corta", CategoriaProducto.TEJA_COLONIAL_CORTA, "IPA",
                5.90, 1.05, 5.68, 0.95, 68000, 142, "/img/teja-colonial.jpg"));

        productoRepository.save(new Producto(
                "Teja Colonial / Terracota — larga", CategoriaProducto.TEJA_COLONIAL_LARGA, "IPA",
                11.80, 1.05, 11.58, 0.95, 128000, 60, "/img/teja-colonial.jpg"));

        productoRepository.save(new Producto(
                "Teja Trapezoidal (Creta alta/baja) — corta", CategoriaProducto.TEJA_TRAPEZOIDAL_CORTA, "IPA",
                5.90, 1.10, 5.70, 1.00, 70000, 95, "/img/teja-trapezoidal.jpg"));

        productoRepository.save(new Producto(
                "Teja Trapezoidal (Creta alta/baja) — larga", CategoriaProducto.TEJA_TRAPEZOIDAL_LARGA, "IPA",
                11.89, 1.10, 11.69, 1.00, 142000, 15, "/img/teja-trapezoidal.jpg"));

        productoRepository.save(new Producto(
                "Manto Impermeabilizante 10x1m", CategoriaProducto.MANTO_IMPERMEABILIZANTE, "Texsa",
                10.0, 1.0, 9.2, 1.0, 95000, 8, "/img/manto.jpg"));

        productoRepository.save(new Producto(
                "Manto Impermeabilizante Kraft 80", CategoriaProducto.MANTO_IMPERMEABILIZANTE, "Kraft 80",
                10.0, 1.0, 9.2, 1.0, 78000, 22, "/img/manto.jpg"));

        Producto sikaflex = new Producto();
        sikaflex.setNombre("Sikaflex Multisellador");
        sikaflex.setCategoria(CategoriaProducto.OTRO);
        sikaflex.setMarca("Sika");
        sikaflex.setPrecio(32000);
        sikaflex.setStock(40);
        sikaflex.setImagenUrl("/img/sika.jpg");
        productoRepository.save(sikaflex);

        Producto lanaFibra = new Producto();
        lanaFibra.setNombre("Lana de Fibra de Vidrio Aislante");
        lanaFibra.setCategoria(CategoriaProducto.OTRO);
        lanaFibra.setMarca("Isover Saint-Gobain");
        lanaFibra.setPrecio(54000);
        lanaFibra.setStock(30);
        lanaFibra.setImagenUrl("/img/isover.jpg");
        productoRepository.save(lanaFibra);
    }
}
