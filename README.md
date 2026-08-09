# Módulo de Servlets y JSP — App de Diagnóstico y Soporte Técnico Remoto y Asistencia Personalizada con Técnicos Locales

Evidencia **GA7-220501096-AA2-EV02** — Módulos de software codificados y probados.

## 1. Descripción del módulo

Este módulo codifica, con Servlets y JSP, tres de las funcionalidades ya
establecidas en los artefactos previos del proyecto (historias de usuario,
casos de uso y prototipos) para el actor **Cliente**:

1. **Registro de usuario** (caso de uso: *Registrarse*).
2. **Inicio de sesión** (caso de uso: *Iniciar sesión*).
3. **Creación y consulta del historial de solicitudes de soporte**
   (casos de uso: *Crear solicitud de soporte* y *Consultar historial de
   solicitudes*), que es la funcionalidad central del proyecto.

## 2. Trazabilidad con los artefactos previos

| Requerimiento funcional (RF) | Caso de uso | Actor | Servlet | Vista JSP |
|---|---|---|---|---|
| RF-01 Registrar usuario | Registrarse | Cliente | `RegistroServlet` (`/registro`) | `registro.jsp` |
| RF-02 Iniciar sesión | Iniciar sesión | Cliente / Técnico | `LoginServlet` (`/login`) | `login.jsp` |
| RF-03 Crear solicitud de soporte | Crear solicitud de soporte | Cliente | `SolicitudServlet` (`/solicitud`) | `solicitud.jsp` |
| RF-04 Consultar historial de solicitudes | Consultar historial | Cliente | `SolicitudServlet` (`/solicitud`) | `solicitud.jsp` |
| — Cerrar sesión | — | Cliente / Técnico | `LogoutServlet` (`/logout`) | — |

## 3. Estructura del proyecto

```
soporte-tecnico-app/
├── pom.xml
├── README.md
├── ENLACE_REPOSITORIO.txt
└── src/main/
    ├── java/com/soporte/
    │   ├── modelo/      -> Usuario.java, Solicitud.java (según diagrama de clases)
    │   ├── dao/         -> UsuarioDAO.java, SolicitudDAO.java (capa de datos)
    │   └── servlet/     -> RegistroServlet, LoginServlet, LogoutServlet, SolicitudServlet
    └── webapp/
        ├── index.jsp, login.jsp, registro.jsp, solicitud.jsp
        ├── css/estilos.css
        └── WEB-INF/web.xml
```

## 4. Tecnologías utilizadas

* Java 11
* Servlets (`javax.servlet-api` 4.0.1, anotación `@WebServlet`)
* JSP + JSTL (`c:if`, `c:choose`, `c:forEach`, Expression Language)
* Maven (empaquetado `.war`)
* Apache Tomcat 9

La capa de datos (`UsuarioDAO`, `SolicitudDAO`) se implementó en memoria
para que el módulo pueda ejecutarse y probarse de forma autónoma, sin
depender de una base de datos externa. Está diseñada para poder
reemplazarse por una implementación JDBC contra PostgreSQL —tecnología
seleccionada en el informe técnico del plan de trabajo— sin modificar los
servlets, en una evidencia posterior.

## 5. Uso de métodos GET y POST

* **GET**: `/registro`, `/login`, `/solicitud` y `/logout` muestran los
  formularios o el historial (no modifican datos).
* **POST**: `/registro`, `/login` y `/solicitud` procesan los formularios
  HTML y modifican el estado del sistema (crean un usuario, inician sesión
  o crean una solicitud). Se aplicó el patrón *Post/Redirect/Get* para
  evitar que al recargar la página se reenvíe el formulario.

## 6. Cómo ejecutar el proyecto

1. Instalar JDK 11+, Maven y Apache Tomcat 9.
2. Compilar el proyecto:
   ```
   mvn clean package
   ```
3. Copiar el archivo generado `target/soporte-tecnico-app.war` a la
   carpeta `webapps` de Tomcat.
4. Iniciar Tomcat y abrir en el navegador:
   ```
   http://localhost:8080/soporte-tecnico-app/
   ```
5. Usuario de prueba precargado: `cliente@demo.com` / `123456`
   (también se puede crear una cuenta nueva desde "Registrarse").

## 7. Pruebas realizadas

* Registro con correo ya existente → el sistema muestra un mensaje de
  error y no crea el usuario duplicado.
* Login con credenciales inválidas → el sistema muestra un mensaje de
  error y no crea la sesión.
* Acceso a `/solicitud` sin sesión activa → redirige automáticamente a
  `/login`.
* Envío del formulario de solicitud con campos vacíos → el servlet
  rechaza la solicitud y vuelve a mostrar el formulario con el error.
* Creación de una solicitud válida → aparece inmediatamente en la tabla
  de historial del cliente autenticado.

## 8. Control de versiones

El proyecto se inicializó con Git (`git init`) y contiene el historial de
commits del desarrollo. El enlace del repositorio remoto (GitHub) se
encuentra en el archivo `ENLACE_REPOSITORIO.txt`.
