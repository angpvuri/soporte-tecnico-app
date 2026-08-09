package com.soporte.modelo;

import java.io.Serializable;

/**
 * Representa a un usuario del sistema. Segun el diagrama de clases del
 * proyecto, un usuario puede tener el rol CLIENTE o TECNICO. El rol
 * ADMINISTRADOR se contempla en el modelo para futuras evidencias.
 */
public class Usuario implements Serializable {

    private int id;
    private String nombreCompleto;
    private String correo;
    private String contrasena;
    private String rol; // CLIENTE, TECNICO o ADMINISTRADOR

    public Usuario() {
    }

    public Usuario(int id, String nombreCompleto, String correo, String contrasena, String rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
