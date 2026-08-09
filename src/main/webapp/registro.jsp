<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro - Soporte Tecnico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<div class="contenedor">
    <h1>Crear cuenta</h1>
    <p>Registrate para solicitar soporte tecnico remoto o asistencia con un tecnico local.</p>

    <!-- Elemento JSP: Expression Language (EL) para mostrar un mensaje de error enviado por el servlet -->
    <c:if test="${not empty mensajeError}">
        <div class="mensaje-error">${mensajeError}</div>
    </c:if>

    <!-- Formulario HTML enviado por metodo POST al RegistroServlet -->
    <form action="registro" method="post">
        <label for="nombreCompleto">Nombre completo</label>
        <input type="text" id="nombreCompleto" name="nombreCompleto" required>

        <label for="correo">Correo electronico</label>
        <input type="email" id="correo" name="correo" required>

        <label for="contrasena">Contrasena</label>
        <input type="password" id="contrasena" name="contrasena" required>

        <label for="rol">Tipo de usuario</label>
        <select id="rol" name="rol">
            <option value="CLIENTE">Cliente</option>
            <option value="TECNICO">Tecnico</option>
        </select>

        <button type="submit">Registrarme</button>
    </form>

    <p class="enlace-secundario">
        ¿Ya tienes cuenta? <a href="login">Inicia sesion aqui</a>
    </p>
</div>
</body>
</html>
