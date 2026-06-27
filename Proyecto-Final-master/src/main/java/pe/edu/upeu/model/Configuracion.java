package pe.edu.upeu.model;

public class Configuracion {

    private int id;

    private String nombreEmpresa;
    private String ruc;
    private String telefono;
    private String correo;
    private String direccion;

    private double tarifa5;
    private double tarifa20;
    private double tarifa50;
    private double tarifaMayor;

    public Configuracion() {
    }

    public Configuracion(int id,
                         String nombreEmpresa,
                         String ruc,
                         String telefono,
                         String correo,
                         String direccion,
                         double tarifa5,
                         double tarifa20,
                         double tarifa50,
                         double tarifaMayor) {

        this.id = id;
        this.nombreEmpresa = nombreEmpresa;
        this.ruc = ruc;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.tarifa5 = tarifa5;
        this.tarifa20 = tarifa20;
        this.tarifa50 = tarifa50;
        this.tarifaMayor = tarifaMayor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getTarifa5() {
        return tarifa5;
    }

    public void setTarifa5(double tarifa5) {
        this.tarifa5 = tarifa5;
    }

    public double getTarifa20() {
        return tarifa20;
    }

    public void setTarifa20(double tarifa20) {
        this.tarifa20 = tarifa20;
    }

    public double getTarifa50() {
        return tarifa50;
    }

    public void setTarifa50(double tarifa50) {
        this.tarifa50 = tarifa50;
    }

    public double getTarifaMayor() {
        return tarifaMayor;
    }

    public void setTarifaMayor(double tarifaMayor) {
        this.tarifaMayor = tarifaMayor;
    }
}