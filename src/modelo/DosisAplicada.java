package modelo;

public class DosisAplicada {
    private int id;
    private String dniPaciente;
    private String vacuna;
    private String fechaAplicacion;
    private int numeroDosis;
    private String observaciones;

    public DosisAplicada() {}

    public DosisAplicada(int id, String dniPaciente, String vacuna, String fechaAplicacion, int numeroDosis, String observaciones) {
        this.id = id;
        this.dniPaciente = dniPaciente;
        this.vacuna = vacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.numeroDosis = numeroDosis;
        this.observaciones = observaciones;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDniPaciente() { return dniPaciente; }
    public void setDniPaciente(String dniPaciente) { this.dniPaciente = dniPaciente; }

    public String getVacuna() { return vacuna; }
    public void setVacuna(String vacuna) { this.vacuna = vacuna; }

    public String getFechaAplicacion() { return fechaAplicacion; }
    public void setFechaAplicacion(String fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; }

    public int getNumeroDosis() { return numeroDosis; }
    public void setNumeroDosis(int numeroDosis) { this.numeroDosis = numeroDosis; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
