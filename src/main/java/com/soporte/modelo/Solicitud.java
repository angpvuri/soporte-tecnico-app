package com.soporte.modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una solicitud de soporte creada por un Cliente.
 * Corresponde a la funcionalidad central del proyecto: el Cliente
 * describe su problema y elige el tipo de atencion que necesita
 * (soporte remoto o asistencia personalizada con tecnico local).
 */
public class Solicitud implements Serializable {

    public static final String ESTADO_PENDIENTE = "PENDIENTE";
    public static final String ESTADO_EN_ATENCION = "EN ATENCION";
    public static final String ESTADO_FINALIZADA = "FINALIZADA";

    private int id;
    private int idCliente;
    private String nombreCliente;
    private String tipoEquipo;
    private String descripcionProblema;
    private String tipoAtencion; // REMOTO o PRESENCIAL
    private String estado;
    private LocalDateTime fechaCreacion;

    public Solicitud() {
        this.estado = ESTADO_PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
    }

    public Solicitud(int id, int idCliente, String nombreCliente, String tipoEquipo,
                      String descripcionProblema, String tipoAtencion) {
        this.id = id;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.tipoEquipo = tipoEquipo;
        this.descripcionProblema = descripcionProblema;
        this.tipoAtencion = tipoAtencion;
        this.estado = ESTADO_PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public String getTipoAtencion() {
        return tipoAtencion;
    }

    public void setTipoAtencion(String tipoAtencion) {
        this.tipoAtencion = tipoAtencion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaCreacionFormateada() {
        return fechaCreacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
