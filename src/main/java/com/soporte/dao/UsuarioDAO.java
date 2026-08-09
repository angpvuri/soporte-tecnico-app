package com.soporte.dao;

import com.soporte.modelo.Usuario;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Capa de acceso a datos para Usuario.
 *
 * En esta evidencia se implementa con una coleccion en memoria para que el
 * modulo pueda ejecutarse y probarse sin depender de una base de datos
 * externa. La firma de los metodos esta pensada para que, en una siguiente
 * evidencia, esta clase pueda reemplazarse por una implementacion con JDBC
 * contra PostgreSQL sin tener que modificar los servlets que la usan.
 */
public class UsuarioDAO {

    // Instancia unica compartida por toda la aplicacion (patron Singleton simple)
    private static final UsuarioDAO INSTANCIA = new UsuarioDAO();

    private final Map<String, Usuario> usuariosPorCorreo = new ConcurrentHashMap<>();
    private final AtomicInteger contadorId = new AtomicInteger(1);

    private UsuarioDAO() {
        // Usuario de prueba para poder iniciar sesion sin registrarse primero
        Usuario demo = new Usuario(contadorId.getAndIncrement(),
                "Cliente de Prueba", "cliente@demo.com", "123456", "CLIENTE");
        usuariosPorCorreo.put(demo.getCorreo(), demo);
    }

    public static UsuarioDAO getInstancia() {
        return INSTANCIA;
    }

    /**
     * Registra un nuevo usuario. Retorna false si el correo ya existe.
     */
    public boolean registrar(Usuario usuario) {
        if (usuariosPorCorreo.containsKey(usuario.getCorreo())) {
            return false;
        }
        usuario.setId(contadorId.getAndIncrement());
        usuariosPorCorreo.put(usuario.getCorreo(), usuario);
        return true;
    }

    /**
     * Valida credenciales de inicio de sesion. Retorna el Usuario si son
     * correctas, o null si el correo no existe o la contrasena no coincide.
     */
    public Usuario validarCredenciales(String correo, String contrasena) {
        Usuario usuario = usuariosPorCorreo.get(correo);
        if (usuario != null && usuario.getContrasena().equals(contrasena)) {
            return usuario;
        }
        return null;
    }

    public boolean existeCorreo(String correo) {
        return usuariosPorCorreo.containsKey(correo);
    }
}
