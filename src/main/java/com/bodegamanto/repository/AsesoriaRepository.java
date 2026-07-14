package com.bodegamanto.repository;

import com.bodegamanto.model.Asesoria;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AsesoriaRepository extends MongoRepository<Asesoria, String> {
    List<Asesoria> findByUsuarioId(String usuarioId);
    List<Asesoria> findByEstado(Asesoria.EstadoAsesoria estado);
}
