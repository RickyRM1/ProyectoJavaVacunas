package modelo;

public class Vacuna {
    private int id;
    private String codigo;
    private String nombre;
    private String fabricante;
    private String tipo;
    private int dosisRequeridas;

    public Vacuna() {}

    public Vacuna(String codigo, String nombre, String fabricante, String tipo, int dosisRequeridas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.tipo = tipo;
        this.dosisRequeridas = dosisRequeridas;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getDosisRequeridas() { return dosisRequeridas; }
    public void setDosisRequeridas(int dosisRequeridas) { this.dosisRequeridas = dosisRequeridas; }
}
