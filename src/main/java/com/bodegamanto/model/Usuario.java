package com.bodegamanto.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    @NotBlank
    private String nombre;

    @NotBlank
    @Email
    private String correo;

    @NotBlank
    private String password; // se guarda encriptada (BCrypt)

    private Rol rol = Rol.USUARIO;

    private boolean activo = true;

    // ---- Recuperación de contraseña ----
    private String resetToken;
    private java.time.LocalDateTime resetTokenExpiracion;

    // ---- Notificaciones personales (opcional) ----
    // Si el usuario configura su propio chat_id, se le notifica a él
    // directamente cuando cambia el estado de SU asesoría.
    private String telegramChatId;

    public Usuario() {
    }

    public Usuario(String nombre, String correo, String password, Rol rol) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.rol = rol;
    }

    // ---- Getters y setters ----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getResetToken() { return resetToken; }
    public void setResetToken(String resetToken) { this.resetToken = resetToken; }

    public java.time.LocalDateTime getResetTokenExpiracion() { return resetTokenExpiracion; }
    public void setResetTokenExpiracion(java.time.LocalDateTime resetTokenExpiracion) { this.resetTokenExpiracion = resetTokenExpiracion; }

    public String getTelegramChatId() { return telegramChatId; }
    public void setTelegramChatId(String telegramChatId) { this.telegramChatId = telegramChatId; }
}
