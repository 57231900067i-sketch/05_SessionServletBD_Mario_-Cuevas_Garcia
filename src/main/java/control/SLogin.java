package control;

import dao.DAOUsuario;
import modelo.Usuario;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class SLogin extends HttpServlet 
{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        response.setContentType("text/html;charset=UTF-8");
        String error = null;

        String correo = request.getParameter("tfCorreo");
        String pass   = request.getParameter("tfPassword");

        if (correo != null && pass != null) 
        {

            DAOUsuario dao = new DAOUsuario();
            Usuario u = dao.login(correo.trim(), pass.trim());

            if (u == null) 
            {
                error = "Correo o contraseña incorrectos.";
            }
            else if ("inactivo".equals(u.getStatus())) 
            {
                error = "Tu cuenta no ha sido verificada. Revisa tu correo.";
            }
            else if ("suspendido".equals(u.getStatus())) 
            {
                error = "Tu cuenta ha sido suspendida. Contacta al administrador.";
            }
            else 
            {
                // Login exitoso
                HttpSession session = request.getSession();
                session.setAttribute("usuarioLogueado", u);

                RequestDispatcher rd = getServletContext().getRequestDispatcher("/admin.jsp");
                rd.forward(request, response);
                return;
            }
        }

        request.setAttribute("error", error);
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/login.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}
