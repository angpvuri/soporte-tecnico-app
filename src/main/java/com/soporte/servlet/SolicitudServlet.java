package com.soporte.servlet;

import com.soporte.dao.SolicitudDAO;
import com.soporte.modelo.Solicitud;
import com.soporte.modelo.Usuario;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Servlet encargado de la funcionalidad central del proyecto: crear una
 * solicitud de soporte y consultar el historial de solicitudes del Cliente.
 *
 * Casos de uso relacionados: "Crear solicitud de soporte" y
 * "Consultar historial de solicitudes" (actor Cliente).
 *
 * GET  -> carga el historial del cliente autenticado y muestra el formulario
 *         de creacion (solicitud.jsp)
 * POST -> valida y guarda la nueva solicitud mediante SolicitudDAO
 */
@WebServlet(name = "SolicitudServlet", urlPatterns = {"/solicitud"})
public class SolicitudServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Usuario usuario = obtenerUsuarioSesion(request);
        if (usuario == null) {
            response.sendRedirect("login");
            return;
        }

        List<Solicitud> historial = SolicitudDAO.getInstancia().listarPorCliente(usuario.getId());
        request.setAttribute("historial", historial);

        RequestDispatcher despachador = request.getRequestDispatcher("solicitud.jsp");
        despachador.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Usuario usuario = obtenerUsuarioSesion(request);
        if (usuario == null) {
            response.sendRedirect("login");
            return;
        }

        String tipoEquipo = request.getParameter("tipoEquipo");
        String descripcionProblema = request.getParameter("descripcionProblema");
        String tipoAtencion = request.getParameter("tipoAtencion"); // REMOTO o PRESENCIAL

        if (tipoEquipo == null || tipoEquipo.trim().isEmpty()
                || descripcionProblema == null || descripcionProblema.trim().isEmpty()
                || tipoAtencion == null || tipoAtencion.trim().isEmpty()) {

            request.setAttribute("mensajeError", "Debe completar todos los campos de la solicitud.");
            request.setAttribute("historial", SolicitudDAO.getInstancia().listarPorCliente(usuario.getId()));
            request.getRequestDispatcher("solicitud.jsp").forward(request, response);
            return;
        }

        Solicitud nuevaSolicitud = new Solicitud();
        nuevaSolicitud.setIdCliente(usuario.getId());
        nuevaSolicitud.setNombreCliente(usuario.getNombreCompleto());
        nuevaSolicitud.setTipoEquipo(tipoEquipo.trim());
        nuevaSolicitud.setDescripcionProblema(descripcionProblema.trim());
        nuevaSolicitud.setTipoAtencion(tipoAtencion);

        SolicitudDAO.getInstancia().crear(nuevaSolicitud);

        // Patron POST-REDIRECT-GET: evita que al recargar la pagina
        // se vuelva a enviar el formulario y se duplique la solicitud.
        response.sendRedirect("solicitud?creada=true");
    }

    private Usuario obtenerUsuarioSesion(HttpServletRequest request) {
        HttpSession sesion = request.getSession(false);
        if (sesion == null) {
            return null;
        }
        return (Usuario) sesion.getAttribute("usuarioAutenticado");
    }
}
