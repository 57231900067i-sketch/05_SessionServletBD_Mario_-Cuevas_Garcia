package dao;

import conexion.ConexionMySQL;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOUsuario 
{

    private Connection        con;
    private PreparedStatement ps;
    private ResultSet         rs;

    public boolean registrar(Usuario u) 
    {
        String sql = "INSERT INTO usuarios (nombre, ap_paterno, ap_materno, correo, password, "
                   + "codigo_verificacion, status) VALUES (?,?,?,?,?,?,'inactivo')";
        try 
        {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApPaterno());
            ps.setString(3, u.getApMaterno());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getPassword());
            ps.setString(6, u.getCodigoVerificacion());
            ps.executeUpdate();
            ps.close(); con.close();
            return true;
        } catch (SQLException e) {
            System.out.println("ERROR REGISTRAR: " + e.getMessage());
            return false;
        }
    }

    public boolean correoExiste(String correo) 
    {
        String sql = "SELECT id FROM usuarios WHERE correo = ?";
        try {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, correo);
            rs  = ps.executeQuery();
            boolean existe = rs.next();
            rs.close(); ps.close(); con.close();
            return existe;
        } catch (SQLException e) { return false; }
    }

    public Usuario login(String correo, String password) 
    {
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ?";
        Usuario u = null;
        try 
        {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, password);
            rs  = ps.executeQuery();
            if (rs.next()) {
                u = new Usuario();
                u.setId           (rs.getInt   ("id"));
                u.setNombre       (rs.getString ("nombre"));
                u.setApPaterno    (rs.getString ("ap_paterno"));
                u.setApMaterno    (rs.getString ("ap_materno"));
                u.setCorreo       (rs.getString ("correo"));
                u.setStatus       (rs.getString ("status"));
                u.setFechaRegistro(rs.getString ("fecha_registro"));
            }
            rs.close(); ps.close(); con.close();
        } catch (SQLException e) {
            System.out.println("ERROR LOGIN: " + e.getMessage());
        }
        return u;
    }

    public boolean verificarCodigo(String correo, String codigo) 
    {
        String sql = "SELECT id FROM usuarios WHERE correo = ? AND codigo_verificacion = ?";
        try {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, codigo);
            rs  = ps.executeQuery();
            boolean ok = rs.next();
            rs.close(); ps.close(); con.close();
            if (ok) { activar(correo); }
            return ok;
        } catch (SQLException e) { return false; }
    }

    public boolean activar(String correo) 
    {
        String sql = "UPDATE usuarios SET status = 'activo', codigo_verificacion = NULL WHERE correo = ?";
        try {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, correo);
            ps.executeUpdate();
            ps.close(); con.close();
            return true;
        } catch (SQLException e) { return false; }
    }

    public boolean cambiarStatus(int id, String status) 
    {
        String sql = "UPDATE usuarios SET status = ? WHERE id = ?";
        try 
        {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt   (2, id);
            ps.executeUpdate();
            ps.close(); con.close();
            return true;
        } catch (SQLException e) { return false; }
    }

    public boolean eliminar(int id) 
    {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try 
        {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close(); con.close();
            return true;
        } catch (SQLException e) { return false; }
    }

    public ArrayList<Usuario> listar() 
    {
        ArrayList<Usuario> list = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY id";
        try 
        {
            con = ConexionMySQL.getConnection();
            ps  = con.prepareStatement(sql);
            rs  = ps.executeQuery();
            while (rs.next()) 
            {
                Usuario u = new Usuario();
                u.setId           (rs.getInt   ("id"));
                u.setNombre       (rs.getString ("nombre"));
                u.setApPaterno    (rs.getString ("ap_paterno"));
                u.setApMaterno    (rs.getString ("ap_materno"));
                u.setCorreo       (rs.getString ("correo"));
                u.setStatus       (rs.getString ("status"));
                u.setFechaRegistro(rs.getString ("fecha_registro"));
                list.add(u);
            }
            rs.close(); ps.close(); con.close();
        } catch (SQLException e) {
            System.out.println("ERROR LISTAR: " + e.getMessage());
        }
        return list;
    }

    public String mostrar() 
    {
        ArrayList<Usuario> list = listar();
        if (list.isEmpty()) 
        {
            return "<tr><td colspan='8' class='empty-msg'>No hay usuarios registrados.</td></tr>";
        }
        String r = "";
        for (Usuario u : list) 
        {
            String statusClass = u.getStatus().equals("activo")     ? "badge-activo"
                               : u.getStatus().equals("suspendido") ? "badge-suspendido"
                               : "badge-inactivo";
            r += "<tr>"
               + "<td>" + u.getId() + "</td>"
               + "<td>" + u.getNombre() + "</td>"
               + "<td>" + u.getApPaterno() + "</td>"
               + "<td>" + u.getApMaterno() + "</td>"
               + "<td>" + u.getCorreo() + "</td>"
               + "<td><span class='" + statusClass + "'>" + u.getStatus() + "</span></td>"
               + "<td>" + (u.getFechaRegistro() != null ? u.getFechaRegistro() : "-") + "</td>"
               + "<td class='acciones'>"
               + "<form method='post' action='SAdmin' style='display:inline'>"
               + "<input type='hidden' name='accion' value='Activar'/>"
               + "<input type='hidden' name='idUsuario' value='" + u.getId() + "'/>"
               + "<button type='submit' class='btn-activar' title='Activar'>✔</button>"
               + "</form>"
               + "<form method='post' action='SAdmin' style='display:inline'>"
               + "<input type='hidden' name='accion' value='Suspender'/>"
               + "<input type='hidden' name='idUsuario' value='" + u.getId() + "'/>"
               + "<button type='submit' class='btn-suspender' title='Suspender'>⏸</button>"
               + "</form>"
               + "<form method='post' action='SAdmin' style='display:inline'>"
               + "<input type='hidden' name='accion' value='Eliminar'/>"
               + "<input type='hidden' name='idUsuario' value='" + u.getId() + "'/>"
               + "<button type='submit' class='btn-eliminar' title='Eliminar'"
               + " onclick=\"return confirm('¿Eliminar este usuario?')\">🗑</button>"
               + "</form>"
               + "</td>"
               + "</tr>";
        }
        return r;
    }
}