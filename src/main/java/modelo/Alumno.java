package modelo;

public class Alumno 
{

    private int    nL;
    private String nombre;
    private String paterno;
    private String materno;
    private double ddi;
    private double dwi;
    private double ecbd;

    public Alumno() {}

    public int    getNL()              { return nL; }
    public void   setNL(int nL)        { this.nL = nL; }

    public String getNombre()          { return nombre; }
    public void   setNombre(String n)  { this.nombre = n; }

    public String getPaterno()         { return paterno; }
    public void   setPaterno(String p) { this.paterno = p; }

    public String getMaterno()         { return materno; }
    public void   setMaterno(String m) { this.materno = m; }

    public double getDdi()             { return ddi; }
    public void   setDdi(double d)     { this.ddi = d; }

    public double getDwi()             { return dwi; }
    public void   setDwi(double d)     { this.dwi = d; }

    public double getEcbd()            { return ecbd; }
    public void   setEcbd(double e)    { this.ecbd = e; }

    public double calcProm() {
        return (ddi + dwi + ecbd) / 3.0;
    }
}
