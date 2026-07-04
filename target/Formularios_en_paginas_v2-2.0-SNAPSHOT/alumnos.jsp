<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Alumno"%>
<%@page import="dao.DAOAlumno"%>
<%!
    DAOAlumno lista = new DAOAlumno();
    Alumno edit = null;
%>

<%
    edit = null;
    if (request.getAttribute("edit") != null)
    {
        edit = (Alumno) request.getAttribute("edit");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>BD con Servlets</title>
    <link href="styles.css" rel="stylesheet">
</head>
<body>

<div class="wrapper">

    <header class="header">
        <span class="header-icon">🎓</span>
        <div>
            <h1>Registro de Calificaciones</h1>
            <p>UTCH — Mario Cuevas García 9A</p>
        </div>
    </header>

    <section class="card">
        <h2 class="section-title">
            <%= (edit != null) ? "Modificar calificaciones" : "Registro de calificaciones" %>
        </h2>

        <form method="post" action="SAlumno">
            <input type="hidden" name="accion"
                   value="<%= (edit != null) ? "Modificar" : "Agregar" %>"/>
            <input type="hidden" name="tfNLOld" id="tfNLOld"
                   value="<%= (edit != null) ? edit.getNL() : "" %>"/>

            <div class="form-grid">
                <div class="field">
                    <label>NL (No. Lista)</label>
                    <input type="text" name="tfNL" id="tfNL"
                           value="<%= (edit != null) ? edit.getNL() : "" %>"
                           placeholder="NL" required/>
                </div>
                <div class="field">
                    <label>Nombre(s)</label>
                    <input type="text" name="tfNombre" id="tfNombre"
                           value="<%= (edit != null) ? edit.getNombre() : "" %>"
                           placeholder="Nombre" required/>
                </div>
                <div class="field">
                    <label>Apellido Paterno</label>
                    <input type="text" name="tfPaterno" id="tfPaterno"
                           value="<%= (edit != null) ? edit.getPaterno() : "" %>"
                           placeholder="Paterno" required/>
                </div>
                <div class="field">
                    <label>Apellido Materno</label>
                    <input type="text" name="tfMaterno" id="tfMaterno"
                           value="<%= (edit != null) ? edit.getMaterno() : "" %>"
                           placeholder="Materno" required/>
                </div>
                <div class="field">
                    <label>DDI</label>
                    <input type="number" name="tfDdi" id="tfDdi"
                           value="<%= (edit != null) ? edit.getDdi() : "" %>"
                           placeholder="0-10" min="0" max="10" step="0.1" required/>
                </div>
                <div class="field">
                    <label>DWI</label>
                    <input type="number" name="tfDwi" id="tfDwi"
                           value="<%= (edit != null) ? edit.getDwi() : "" %>"
                           placeholder="0-10" min="0" max="10" step="0.1" required/>
                </div>
                <div class="field">
                    <label>ECBD</label>
                    <input type="number" name="tfEcbd" id="tfEcbd"
                           value="<%= (edit != null) ? edit.getEcbd() : "" %>"
                           placeholder="0-10" min="0" max="10" step="0.1" required/>
                </div>
            </div>

            <div class="btn-row">
                <input type="submit"
                       value="<%= (edit != null) ? "Modificar" : "Agregar" %>"
                       class="btn <%= (edit != null) ? "orange" : "green" %>"/>
                <a href="SAlumno" class="btn gray">↺ Limpiar</a>
            </div>
        </form>
    </section>

    <!-- Tabla generada por DAOAlumno.mostrar() -->
    <section class="card">
        <%= lista.mostrar() %>
    </section>

</div>
</body>
</html>
