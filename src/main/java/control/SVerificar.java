package control;

import dao.DAOUsuario;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class SVerificar extends HttpServlet 
{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        response.setContentType("text/html;charset=UTF-8");

        String codigo = request.getParameter("tfCodigo");
        HttpSession session = request.getSession();
        String correo = (String) session.getAttribute("correoVerificar");

        String error = null;
        String exito = null;

        if (correo == null) 
        {
            response.sendRedirect("registro.jsp");
            return;
        }

        if (codigo != null && !codigo.trim().isEmpty()) 
        {
            DAOUsuario dao = new DAOUsuario();
            boolean ok = dao.verificarCodigo(correo, codigo.trim());

            if (ok) 
            {
                session.removeAttribute("correoVerificar");
                session.removeAttribute("nombreVerificar");
                exito = "¡Cuenta verificada! Ya puedes iniciar sesión.";
                request.setAttribute("exito", exito);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/login.jsp");
                rd.forward(request, response);
                return;
            } else {
                error = "Código incorrecto. Verifica tu correo e intenta de nuevo.";
            }
        }

        request.setAttribute("error", error);
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/verificar.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}
