package com.soporte.servlet;

import com.soporte.dao.UsuarioDAO;
import com.soporte.modelo.Usuario;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet encargado del inicio de sesion.
 * Caso de uso relacionado: "Iniciar sesion" (actores Cliente y Tecnico).
 *
 * GET  -> muestra el formulario de inicio de sesion (login.jsp)
 * POST -> valida credenciales contra UsuarioDAO y crea la sesion HTTP
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher despachador = request.getRequestDispatcher("login.jsp");
        despachador.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        Usuario usuario = UsuarioDAO.getInstancia().validarCredenciales(correo, contrasena);

        if (usuario == null) {
            request.setAttribute("mensajeError", "Correo o contrasena incorrectos.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // Se guarda el usuario autenticado en la sesion para identificar
        // su rol (Cliente/Tecnico) en las demas pantallas del sistema.
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("usuarioAutenticado", usuario);

        response.sendRedirect("solicitud");
    }
}
