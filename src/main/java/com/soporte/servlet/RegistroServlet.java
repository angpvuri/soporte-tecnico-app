package com.soporte.servlet;

import com.soporte.dao.UsuarioDAO;
import com.soporte.modelo.Usuario;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet encargado del registro de un nuevo Cliente.
 * Caso de uso relacionado: "Registrarse" (actor Cliente).
 *
 * GET  -> muestra el formulario de registro (registro.jsp)
 * POST -> valida y guarda los datos del formulario mediante UsuarioDAO
 */
@WebServlet(name = "RegistroServlet", urlPatterns = {"/registro"})
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher despachador = request.getRequestDispatcher("registro.jsp");
        despachador.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombreCompleto = request.getParameter("nombreCompleto");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String rol = request.getParameter("rol"); // CLIENTE o TECNICO

        // Validacion basica de campos obligatorios (formulario HTML + servlet)
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()
                || correo == null || correo.trim().isEmpty()
                || contrasena == null || contrasena.trim().isEmpty()) {
            request.setAttribute("mensajeError", "Todos los campos son obligatorios.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombreCompleto(nombreCompleto.trim());
        nuevoUsuario.setCorreo(correo.trim().toLowerCase());
        nuevoUsuario.setContrasena(contrasena);
        nuevoUsuario.setRol(rol != null ? rol : "CLIENTE");

        boolean registrado = UsuarioDAO.getInstancia().registrar(nuevoUsuario);

        if (!registrado) {
            request.setAttribute("mensajeError", "Ya existe una cuenta registrada con ese correo.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        // Registro exitoso: se redirige al login para que el usuario inicie sesion
        response.sendRedirect("login?registroExitoso=true");
    }
}
