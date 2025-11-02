package modelo;

public class SesionUsuario {
    private static int idUsuario;
    private static String nombre;
    private static String tipo;
    private static int idEstablecimiento;

    public static int getIdUsuario() { return idUsuario; }
    public static void setIdUsuario(int idUsuario) { SesionUsuario.idUsuario = idUsuario; }

    public static String getNombre() { return nombre; }
    public static void setNombre(String nombre) { SesionUsuario.nombre = nombre; }

    public static String getTipo() { return tipo; }
    public static void setTipo(String tipo) { SesionUsuario.tipo = tipo; }

    public static int getIdEstablecimiento() { return idEstablecimiento; }
    public static void setIdEstablecimiento(int idEstablecimiento) { SesionUsuario.idEstablecimiento = idEstablecimiento; }

    public static void cerrarSesion() {
        idUsuario = 0;
        nombre = null;
        tipo = null;
        idEstablecimiento = 0;
    }
}
