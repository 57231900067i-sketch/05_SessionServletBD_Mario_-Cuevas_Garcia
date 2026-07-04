package control;

import dao.DAOUsuario;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class SAdmin extends HttpServlet 
{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        response.setContentType("text/html;charset=UTF-8");

        // Verificar sesión activa
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) 
        {
            response.sendRedirect("login.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        DAOUsuario dao = new DAOUsuario();

        if ("Activar".equals(accion)) 
        {
            int id = Integer.parseInt(request.getParameter("idUsuario"));
            dao.cambiarStatus(id, "activo");
        }
        else if ("Suspender".equals(accion)) 
        {
            int id = Integer.parseInt(request.getParameter("idUsuario"));
            dao.cambiarStatus(id, "suspendido");
        }
        else if ("Inactivar".equals(accion)) 
        {
            int id = Integer.parseInt(request.getParameter("idUsuario"));
            dao.cambiarStatus(id, "inactivo");
        }
        else if ("Eliminar".equals(accion)) 
        {
            int id = Integer.parseInt(request.getParameter("idUsuario"));
            dao.eliminar(id);
        }
        else if ("Logout".equals(accion)) 
        {
            session.invalidate();
            response.sendRedirect("login.jsp");
            return;
        }

        RequestDispatcher rd = getServletContext().getRequestDispatcher("/admin.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}
