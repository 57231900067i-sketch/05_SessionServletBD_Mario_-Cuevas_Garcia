<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>
<%@page import="dao.DAOUsuario"%>
<%
    // Proteger página
    if (session.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    Usuario logueado = (Usuario) session.getAttribute("usuarioLogueado");
    DAOUsuario dao = new DAOUsuario();
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel Admin — UTCH</title>
    <link href="styles.css" rel="stylesheet">
</head>
<body>
<div class="wrapper">

    <!-- HEADER -->
    <header class="header">
        <span class="header-icon">🎓</span>
        <div style="flex:1">
            <h1>Panel de Administración</h1>
            <p>UTCH — Mario Cuevas García 9A</p>
        </div>
        <div style="text-align:right">
            <span style="font-size:.82rem;color:#bfdbfe">
                👤 <%= logueado.getNombreCompleto() %>
            </span><br>
            <form method="post" action="SAdmin" style="display:inline">
                <input type="hidden" name="accion" value="Logout"/>
                <button type="submit" class="btn-logout">Cerrar sesión</button>
            </form>
        </div>
    </header>

    <!-- NAV TABS -->
    <div class="nav-tabs">
        <a href="alumnos.jsp" class="nav-tab">📊 Alumnos</a>
        <a href="admin.jsp"   class="nav-tab active">👥 Usuarios</a>
    </div>

    <!-- TABLA USUARIOS -->
    <section class="card">
        <div class="table-header">
            <h2 class="section-title">👥 Gestión de Usuarios</h2>
            <a href="registro.jsp" class="btn green" style="padding:7px 18px;font-size:.82rem">+ Nuevo usuario</a>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Ap. Paterno</th>
                        <th>Ap. Materno</th>
                        <th>Correo</th>
                        <th>Status</th>
                        <th>Registro</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%= dao.mostrar() %>
                </tbody>
            </table>
        </div>
    </section>

</div>
</body>
</html>
