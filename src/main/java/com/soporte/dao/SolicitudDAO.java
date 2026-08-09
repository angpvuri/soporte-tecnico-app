package com.soporte.dao;

import com.soporte.modelo.Solicitud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Capa de acceso a datos para Solicitud de soporte.
 * Implementacion en memoria, pensada para migrar despues a JDBC/PostgreSQL
 * (ver comentario en UsuarioDAO).
 */
public class SolicitudDAO {

    private static final SolicitudDAO INSTANCIA = new SolicitudDAO();

    private final List<Solicitud> solicitudes = new CopyOnWriteArrayList<>();
    private final AtomicInteger contadorId = new AtomicInteger(1);

    private SolicitudDAO() {
    }

    public static SolicitudDAO getInstancia() {
        return INSTANCIA;
    }

    public void crear(Solicitud solicitud) {
        solicitud.setId(contadorId.getAndIncrement());
        solicitudes.add(solicitud);
    }

    /**
     * Historial de solicitudes de un cliente especifico, mas recientes primero.
     */
    public List<Solicitud> listarPorCliente(int idCliente) {
        List<Solicitud> resultado = new ArrayList<>();
        for (Solicitud s : solicitudes) {
            if (s.getIdCliente() == idCliente) {
                resultado.add(s);
            }
        }
        Collections.reverse(resultado);
        return resultado;
    }

    public List<Solicitud> listarTodas() {
        List<Solicitud> resultado = new ArrayList<>(solicitudes);
        Collections.reverse(resultado);
        return resultado;
    }
}
