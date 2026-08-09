<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Solicitudes de soporte</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<div class="contenedor ancho">
    <div class="top-bar">
        <h1>Solicitud de soporte tecnico</h1>
        <!-- EL para mostrar el nombre del usuario guardado en la sesion -->
        <a href="logout">Cerrar sesion (${sessionScope.usuarioAutenticado.nombreCompleto})</a>
    </div>

    <p>Cuentanos que problema tecnico presentas. Puedes elegir soporte remoto
        o asistencia personalizada con un tecnico local.</p>

    <c:if test="${not empty mensajeError}">
        <div class="mensaje-error">${mensajeError}</div>
    </c:if>

    <c:if test="${param.creada == 'true'}">
        <div class="mensaje-exito">Tu solicitud fue registrada correctamente.</div>
    </c:if>

    <!-- Formulario HTML enviado por metodo POST al SolicitudServlet -->
    <form action="solicitud" method="post">
        <label for="tipoEquipo">Tipo de equipo</label>
        <input type="text" id="tipoEquipo" name="tipoEquipo"
               placeholder="Ej: portatil, celular, impresora" required>

        <label for="descripcionProblema">Descripcion del problema</label>
        <textarea id="descripcionProblema" name="descripcionProblema" rows="4" required></textarea>

        <label for="tipoAtencion">Tipo de atencion requerida</label>
        <select id="tipoAtencion" name="tipoAtencion">
            <option value="REMOTO">Soporte remoto</option>
            <option value="PRESENCIAL">Asistencia personalizada (tecnico local)</option>
        </select>

        <button type="submit">Enviar solicitud</button>
    </form>

    <h1>Historial de solicitudes</h1>

    <!-- Elemento JSP: JSTL c:forEach para recorrer el historial enviado desde el servlet (metodo GET) -->
    <c:choose>
        <c:when test="${empty historial}">
            <p>Aun no has creado solicitudes de soporte.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>#</th>
                    <th>Equipo</th>
                    <th>Problema</th>
                    <th>Atencion</th>
                    <th>Estado</th>
                    <th>Fecha</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="s" items="${historial}">
                    <tr>
                        <td>${s.id}</td>
                        <td>${s.tipoEquipo}</td>
                        <td>${s.descripcionProblema}</td>
                        <td>
                            <c:choose>
                                <c:when test="${s.tipoAtencion == 'REMOTO'}">Soporte remoto</c:when>
                                <c:otherwise>Asistencia presencial</c:otherwise>
                            </c:choose>
                        </td>
                        <td><span class="badge">${s.estado}</span></td>
                        <td>${s.fechaCreacionFormateada}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
