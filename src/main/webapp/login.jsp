<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Iniciar sesion - Soporte Tecnico</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<div class="contenedor">
    <h1>Iniciar sesion</h1>
    <p>Accede para gestionar tus solicitudes de soporte tecnico.</p>

    <c:if test="${not empty mensajeError}">
        <div class="mensaje-error">${mensajeError}</div>
    </c:if>

    <!-- Parametro de la URL enviado por RegistroServlet tras un registro exitoso (metodo GET) -->
    <c:if test="${param.registroExitoso == 'true'}">
        <div class="mensaje-exito">Cuenta creada correctamente. Ya puedes iniciar sesion.</div>
    </c:if>

    <!-- Formulario HTML enviado por metodo POST al LoginServlet -->
    <form action="login" method="post">
        <label for="correo">Correo electronico</label>
        <input type="email" id="correo" name="correo" required value="cliente@demo.com">

        <label for="contrasena">Contrasena</label>
        <input type="password" id="contrasena" name="contrasena" required value="123456">

        <button type="submit">Ingresar</button>
    </form>

    <p class="enlace-secundario">
        Usuario de prueba precargado: <strong>cliente@demo.com / 123456</strong>
    </p>
    <p class="enlace-secundario">
        ¿No tienes cuenta? <a href="registro">Registrate aqui</a>
    </p>
</div>
</body>
</html>
