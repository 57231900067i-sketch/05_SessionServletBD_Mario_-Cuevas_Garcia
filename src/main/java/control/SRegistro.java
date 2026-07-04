package control;

import dao.DAOUsuario;
import modelo.Usuario;
import util.EnviarCorreo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class SRegistro extends HttpServlet 
{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        response.setContentType("text/html;charset=UTF-8");
        String accion = request.getParameter("accion");
        String error  = null;

        if ("Registrar".equals(accion)) 
        {

            String nombre    = request.getParameter("tfNombre");
            String apPaterno = request.getParameter("tfApPaterno");
            String apMaterno = request.getParameter("tfApMaterno");
            String correo    = request.getParameter("tfCorreo");
            String pass      = request.getParameter("tfPassword");
            String pass2     = request.getParameter("tfPassword2");

            // ── Validaciones ──────────────────────────────────────
            if (nombre == null || nombre.trim().isEmpty() ||
                apPaterno == null || apPaterno.trim().isEmpty() ||
                correo == null || correo.trim().isEmpty() ||
                pass == null || pass.trim().isEmpty()) {
                error = "Todos los campos son obligatorios.";
            }
            else if (!pass.equals(pass2)) 
            {
                error = "Las contraseñas no coinciden.";
            }
            else if (pass.length() < 10) 
            {
                error = "La contraseña debe tener al menos 10 caracteres.";
            }
            else if (!pass.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{10,}$")) 
            {
                error = "La contraseña debe contener: mayúscula, minúscula, número y signo especial (!@#$%^&*).";
            }
            else 
            {
                DAOUsuario dao = new DAOUsuario();

                if (dao.correoExiste(correo.trim())) 
                {
                    error = "Este correo ya está registrado.";
                } else {
                    String codigo = EnviarCorreo.generarCodigo();

                    Usuario u = new Usuario();
                    u.setNombre            (nombre.trim());
                    u.setApPaterno         (apPaterno.trim());
                    u.setApMaterno         (apMaterno != null ? apMaterno.trim() : "");
                    u.setCorreo            (correo.trim());
                    u.setPassword          (pass);
                    u.setCodigoVerificacion(codigo);

                    boolean guardado = dao.registrar(u);

                    if (guardado) 
                    {
                        // Guardar en sesión
                        HttpSession session = request.getSession();
                        session.setAttribute("correoVerificar", correo.trim());
                        session.setAttribute("nombreVerificar", nombre.trim());
                        session.setAttribute("codigoVerificar", codigo);

                        // Intentar enviar correo
                        String exito;
                        try 
                        {
                            boolean enviado = EnviarCorreo.enviarCodigo(correo.trim(), codigo, nombre.trim());
                            if (enviado) 
                            {
                                exito = "✔ Registro exitoso. Revisa tu correo <strong>"
                                      + correo.trim() + "</strong> — el código fue enviado.";
                            } else 
                            {
                                exito = "✔ Registrado. No se pudo enviar el correo. "
                                      + "Tu código es: <strong>" + codigo + "</strong>";
                            }
                        } catch (Exception ex) {
                            exito = "✔ Registrado. Tu código de verificación es: <strong>"
                                  + codigo + "</strong>";
                        }

                        request.setAttribute("exito", exito);
                        RequestDispatcher rd = getServletContext()
                                .getRequestDispatcher("/verificar.jsp");
                        rd.forward(request, response);
                        return;
                    } else {
                        error = "Error al guardar el usuario. Intenta de nuevo.";
                    }
                }
            }
        }

        request.setAttribute("error", error);
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/registro.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}