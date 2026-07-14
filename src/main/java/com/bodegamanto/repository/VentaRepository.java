package com.bodegamanto.repository;

import com.bodegamanto.model.Venta;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VentaRepository extends MongoRepository<Venta, String> {
    List<Venta> findByFechaAfterOrderByFechaDesc(LocalDateTime desde);
    List<Venta> findAllByOrderByFechaDesc();
}
