package com.bodegamanto.repository;

import com.bodegamanto.model.CategoriaProducto;
import com.bodegamanto.model.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductoRepository extends MongoRepository<Producto, String> {
    List<Producto> findByCategoria(CategoriaProducto categoria);
    List<Producto> findByStockLessThanEqual(int stockMinimo);
}
