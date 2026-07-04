<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Verificar cuenta — UTCH</title>
    <link href="styles.css" rel="stylesheet">
</head>
<body class="auth-body">
<div class="auth-card">

    <div class="auth-header">
        <span class="auth-icon">📧</span>
        <h1>Verificar cuenta</h1>
        <p>Ingresa el código de 6 dígitos que enviamos a tu correo</p>
    </div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">⚠ <%= request.getAttribute("error") %></div>
    <% } %>
    <% if (request.getAttribute("exito") != null) { %>
        <div class="alert alert-exito"><%=request.getAttribute("exito")%></div>
    <% } %>

    <form method="post" action="SVerificar" id="formVerificar">
        <div class="field" style="text-align:center">
            <label>Código de verificación</label>
            <input type="text" name="tfCodigo" id="tfCodigo"
                   placeholder="Ingresa tu código"
                   maxlength="6"
                   style="text-align:center;font-size:1.8rem;letter-spacing:.4em;
                          font-weight:700;padding:14px;width:100%"
                   required autofocus/>
        </div>
        <button type="submit" class="btn-full blue" style="margin-top:8px">Verificar</button>
    </form>

    <p class="auth-link">¿No recibiste el código? <a href="registro.jsp">Volver al registro</a></p>
</div>

<script>
// Solo permite números
document.getElementById('tfCodigo').addEventListener('input', function() {
    this.value = this.value.replace(/[^0-9]/g, '');
});
</script>
</body>
</html>
