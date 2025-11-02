package modelo;

public class ConsultaPaciente {
    private String dni;
    private String nombrePaciente;
    private String vacuna;
    private String fechaAplicacion;
    private String establecimiento;
    private int numeroDosis;

    public ConsultaPaciente() {}

    public ConsultaPaciente(String dni, String nombrePaciente, String vacuna, String fechaAplicacion, String establecimiento, int numeroDosis) {
        this.dni = dni;
        this.nombrePaciente = nombrePaciente;
        this.vacuna = vacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.establecimiento = establecimiento;
        this.numeroDosis = numeroDosis;
    }

    // Getters y setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }

    public String getVacuna() { return vacuna; }
    public void setVacuna(String vacuna) { this.vacuna = vacuna; }

    public String getFechaAplicacion() { return fechaAplicacion; }
    public void setFechaAplicacion(String fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; }

    public String getEstablecimiento() { return establecimiento; }
    public void setEstablecimiento(String establecimiento) { this.establecimiento = establecimiento; }

    public int getNumeroDosis() { return numeroDosis; }
    public void setNumeroDosis(int numeroDosis) { this.numeroDosis = numeroDosis; }
}
