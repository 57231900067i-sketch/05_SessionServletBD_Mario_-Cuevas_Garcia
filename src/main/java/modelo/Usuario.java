package modelo;

public class Usuario 
{

    private int    id;
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String correo;
    private String password;
    private String codigoVerificacion;
    private String status;   // activo | inactivo | suspendido
    private String fechaRegistro;

    public Usuario() {}

    public int    getId()                        { return id; }
    public void   setId(int id)                  { this.id = id; }

    public String getNombre()                    { return nombre; }
    public void   setNombre(String nombre)       { this.nombre = nombre; }

    public String getApPaterno()                 { return apPaterno; }
    public void   setApPaterno(String apPaterno) { this.apPaterno = apPaterno; }

    public String getApMaterno()                 { return apMaterno; }
    public void   setApMaterno(String apMaterno) { this.apMaterno = apMaterno; }

    public String getCorreo()                    { return correo; }
    public void   setCorreo(String correo)       { this.correo = correo; }

    public String getPassword()                  { return password; }
    public void   setPassword(String password)   { this.password = password; }

    public String getCodigoVerificacion()                          { return codigoVerificacion; }
    public void   setCodigoVerificacion(String codigoVerificacion) { this.codigoVerificacion = codigoVerificacion; }

    public String getStatus()                    { return status; }
    public void   setStatus(String status)       { this.status = status; }

    public String getFechaRegistro()                       { return fechaRegistro; }
    public void   setFechaRegistro(String fechaRegistro)   { this.fechaRegistro = fechaRegistro; }

    public String getNombreCompleto() {
        return nombre + " " + apPaterno + " " + apMaterno;
    }
}
