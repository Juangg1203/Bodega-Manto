package com.bodegamanto.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "asesorias")
public class Asesoria {

    @Id
    private String id;

    private String usuarioId;
    private String usuarioNombre;

    @NotBlank
    private String tipoProyecto;

    @NotBlank
    private String detalle;

    private EstadoAsesoria estado = EstadoAsesoria.PENDIENTE;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private String respuestaAdmin;

    public enum EstadoAsesoria { PENDIENTE, EN_PROCESO, RESUELTO }

    public Asesoria() {
    }

    // ---- Getters y setters ----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getTipoProyecto() { return tipoProyecto; }
    public void setTipoProyecto(String tipoProyecto) { this.tipoProyecto = tipoProyecto; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }

    public EstadoAsesoria getEstado() { return estado; }
    public void setEstado(EstadoAsesoria estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getRespuestaAdmin() { return respuestaAdmin; }
    public void setRespuestaAdmin(String respuestaAdmin) { this.respuestaAdmin = respuestaAdmin; }
}
