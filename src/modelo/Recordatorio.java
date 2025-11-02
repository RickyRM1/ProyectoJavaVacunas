package modelo;

public class Recordatorio {
    private int id;
    private String dniPaciente;
    private String vacuna;
    private String fechaProxima;
    private String estado;
    private String mensaje;

    public Recordatorio() {}

    public Recordatorio(int id, String dniPaciente, String vacuna, String fechaProxima, String estado, String mensaje) {
        this.id = id;
        this.dniPaciente = dniPaciente;
        this.vacuna = vacuna;
        this.fechaProxima = fechaProxima;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDniPaciente() { return dniPaciente; }
    public void setDniPaciente(String dniPaciente) { this.dniPaciente = dniPaciente; }

    public String getVacuna() { return vacuna; }
    public void setVacuna(String vacuna) { this.vacuna = vacuna; }

    public String getFechaProxima() { return fechaProxima; }
    public void setFechaProxima(String fechaProxima) { this.fechaProxima = fechaProxima; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
