package modelo;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private String clave;
    private String tipo; // "ADMIN" o "USUARIO"
    private int idEstablecimiento; // FK a establecimientos

    public Usuario() {}

    public Usuario(int id, String nombre, String correo, String clave, String tipo, int idEstablecimiento) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.clave = clave;
        this.tipo = tipo;
        this.idEstablecimiento = idEstablecimiento;
    }

    public Usuario(String nombre, String correo, String clave, String tipo, int idEstablecimiento) {
        this.nombre = nombre;
        this.correo = correo;
        this.clave = clave;
        this.tipo = tipo;
        this.idEstablecimiento = idEstablecimiento;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getIdEstablecimiento() { return idEstablecimiento; }
    public void setIdEstablecimiento(int idEstablecimiento) { this.idEstablecimiento = idEstablecimiento; }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + correo + ")";
    }
}
