<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Iniciar Sesión — UTCH</title>
    <link href="styles.css" rel="stylesheet">
</head>
<body class="auth-body">
<div class="auth-card">

    <div class="auth-header">
        <span class="auth-icon">🎓</span>
        <h1>Sistema UTCH</h1>
        <p>Inicia sesión para continuar</p>
    </div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">⚠ <%= request.getAttribute("error") %></div>
    <% } %>
    <% if (request.getAttribute("exito") != null) { %>
        <div class="alert alert-exito">✔ <%= request.getAttribute("exito") %></div>
    <% } %>

    <form method="post" action="SLogin">
        <div class="field">
            <label>Correo electrónico</label>
            <input type="email" name="tfCorreo" placeholder="tu@correo.com" required autofocus/>
        </div>
        <div class="field">
            <label>Contraseña</label>
            <input type="password" name="tfPassword" placeholder="••••••••" required/>
        </div>
        <button type="submit" class="btn-full green">Iniciar Sesión</button>
    </form>

    <p class="auth-link">¿No tienes cuenta? <a href="registro.jsp">Regístrate</a></p>
</div>
</body>
</html>
