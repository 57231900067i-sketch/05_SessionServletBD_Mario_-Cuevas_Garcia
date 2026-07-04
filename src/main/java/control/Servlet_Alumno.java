package control;

import modelo.Alumno;
import dao.DAOAlumno;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Servlet_Alumno extends HttpServlet
{
    private Alumno    alumno;
    private DAOAlumno dao;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        response.setContentType("text/html;charset=UTF-8");
        Alumno edit = null;

        try
        {
            String accion = request.getParameter("accion");

            if ("Agregar".equals(accion))
            {
                alumno = new Alumno();
                alumno.setNL     (Integer.parseInt(request.getParameter("tfNL")));
                alumno.setNombre (request.getParameter("tfNombre"));
                alumno.setPaterno(request.getParameter("tfPaterno"));
                alumno.setMaterno(request.getParameter("tfMaterno"));
                alumno.setDdi    (Double.parseDouble(request.getParameter("tfDdi")));
                alumno.setDwi    (Double.parseDouble(request.getParameter("tfDwi")));
                alumno.setEcbd   (Double.parseDouble(request.getParameter("tfEcbd")));
                dao = new DAOAlumno();
                dao.agregar(alumno);
                request.setAttribute("edit", edit);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/alumnos.jsp");
                rd.forward(request, response);
            }
            else if ("Editar".equals(accion))
            {
                dao  = new DAOAlumno();
                edit = dao.buscar(Integer.parseInt(request.getParameter("tfNL")));
                request.setAttribute("edit", edit);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/alumnos.jsp");
                rd.forward(request, response);
            }
            else if ("Modificar".equals(accion))
            {
                alumno = new Alumno();
                alumno.setNL     (Integer.parseInt(request.getParameter("tfNL")));
                alumno.setNombre (request.getParameter("tfNombre"));
                alumno.setPaterno(request.getParameter("tfPaterno"));
                alumno.setMaterno(request.getParameter("tfMaterno"));
                alumno.setDdi    (Double.parseDouble(request.getParameter("tfDdi")));
                alumno.setDwi    (Double.parseDouble(request.getParameter("tfDwi")));
                alumno.setEcbd   (Double.parseDouble(request.getParameter("tfEcbd")));
                dao = new DAOAlumno();
                dao.editar(alumno, Integer.parseInt(request.getParameter("tfNLOld")));
                edit = null;
                request.setAttribute("edit", edit);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/alumnos.jsp");
                rd.forward(request, response);
            }
            else if ("Eliminar".equals(accion))
            {
                int nl = Integer.parseInt(request.getParameter("tfNL"));
                dao = new DAOAlumno();
                dao.eliminar(nl);
                request.setAttribute("edit", edit);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/alumnos.jsp");
                rd.forward(request, response);
            }
            else
            {
                request.setAttribute("edit", edit);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/alumnos.jsp");
                rd.forward(request, response);
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}