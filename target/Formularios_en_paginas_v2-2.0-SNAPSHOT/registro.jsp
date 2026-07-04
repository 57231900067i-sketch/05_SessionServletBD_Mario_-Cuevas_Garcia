<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro — UTCH</title>
    <link href="styles.css" rel="stylesheet">
</head>
<body class="auth-body">
<div class="auth-card wide">

    <div class="auth-header">
        <span class="auth-icon">📝</span>
        <h1>Crear cuenta</h1>
        <p>Completa tus datos para registrarte</p>
    </div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">⚠ <%= request.getAttribute("error") %></div>
    <% } %>

    <form method="post" action="SRegistro" id="formRegistro">
        <input type="hidden" name="accion" value="Registrar"/>

        <div class="form-grid2">
            <div class="field">
                <label>Nombre(s) *</label>
                <input type="text" name="tfNombre" placeholder="Nombre" required/>
            </div>
            <div class="field">
                <label>Apellido Paterno *</label>
                <input type="text" name="tfApPaterno" placeholder="Paterno" required/>
            </div>
            <div class="field">
                <label>Apellido Materno</label>
                <input type="text" name="tfApMaterno" placeholder="Materno"/>
            </div>
            <div class="field">
                <label>Correo electrónico *</label>
                <input type="email" name="tfCorreo" placeholder="tu@correo.com" required/>
            </div>

            <div class="field">
                <label>Contraseña *</label>
                <div style="position:relative">
                    <input type="password" name="tfPassword" id="tfPassword"
                           placeholder="Mín. 10 caracteres" required
                           style="padding-right:40px;width:100%"/>
                    <span onclick="togglePass('tfPassword')"
                          style="position:absolute;right:10px;top:50%;
                                 transform:translateY(-50%);cursor:pointer;
                                 font-size:1rem;user-select:none">👁</span>
                </div>
                <div id="requisitos" style="margin-top:8px;font-size:.78rem;line-height:2">
                    <div id="req-len" class="req-item"><span class="req-icon">○</span> Mínimo 10 caracteres</div>
                    <div id="req-may" class="req-item"><span class="req-icon">○</span> Una letra mayúscula</div>
                    <div id="req-min" class="req-item"><span class="req-icon">○</span> Una letra minúscula</div>
                    <div id="req-num" class="req-item"><span class="req-icon">○</span> Un número</div>
                    <div id="req-esp" class="req-item"><span class="req-icon">○</span> Un signo especial (!@#$%^&*)</div>
                </div>
                <small id="passError" style="color:#dc2626;font-size:.75rem"></small>
            </div>

            <div class="field">
                <label>Confirmar contraseña *</label>
                <div style="position:relative">
                    <input type="password" name="tfPassword2" id="tfPassword2"
                           placeholder="Repite la contraseña" required
                           style="padding-right:40px;width:100%"/>
                    <span onclick="togglePass('tfPassword2')"
                          style="position:absolute;right:10px;top:50%;
                                 transform:translateY(-50%);cursor:pointer;
                                 font-size:1rem;user-select:none">👁</span>
                </div>
                <small id="pass2Error" style="color:#dc2626;font-size:.75rem"></small>
            </div>
        </div>

        <button type="submit" class="btn-full green" style="margin-top:8px">Registrarme</button>
    </form>

    <p class="auth-link">¿Ya tienes cuenta? <a href="login.jsp">Iniciar sesión</a></p>
</div>

<style>
.req-item {
    color: #94a3b8;
    transition: color 0.2s;
    display: flex;
    align-items: center;
    gap: 6px;
}
.req-item.cumplido {
    color: #16a34a;
    font-weight: 600;
}
.req-icon {
    font-size: .85rem;
    width: 16px;
    display: inline-block;
    text-align: center;
}
</style>

<script>
function togglePass(id) {
    const inp = document.getElementById(id);
    inp.type = inp.type === 'password' ? 'text' : 'password';
}

function checkReq(id, ok) {
    const el   = document.getElementById(id);
    const icon = el.querySelector('.req-icon');
    if (ok) {
        el.classList.add('cumplido');
        icon.textContent = '✔';
    } else {
        el.classList.remove('cumplido');
        icon.textContent = '○';
    }
}

document.getElementById('tfPassword').addEventListener('input', function() {
    const pass = this.value;
    checkReq('req-len', pass.length >= 10);
    checkReq('req-may', /[A-Z]/.test(pass));
    checkReq('req-min', /[a-z]/.test(pass));
    checkReq('req-num', /\d/.test(pass));
    checkReq('req-esp', /[!@#$%^&*]/.test(pass));
});

document.getElementById('formRegistro').addEventListener('submit', function(e) {
    const pass  = document.getElementById('tfPassword').value;
    const pass2 = document.getElementById('tfPassword2').value;
    const regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*]).{10,}$/;
    const err   = document.getElementById('passError');
    const err2  = document.getElementById('pass2Error');

    err.textContent  = '';
    err2.textContent = '';

    if (!regex.test(pass)) {
        e.preventDefault();
        err.textContent = 'La contraseña no cumple todos los requisitos.';
        return;
    }
    if (pass !== pass2) {
        e.preventDefault();
        err2.textContent = 'Las contraseñas no coinciden.';
        return;
    }
});
</script>
</body>
</html>