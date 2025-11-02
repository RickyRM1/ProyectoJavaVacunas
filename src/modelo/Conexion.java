package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/vacunacion_final?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Connection cn = null;

    public static Connection getConexion() {
        try {
            if (cn == null || cn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                cn = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Driver JDBC no encontrado: " + ex.getMessage());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al conectar con la BD: " + ex.getMessage());
        }
        return cn;
    }

    public static void cerrar() {
        try {
            if (cn != null && !cn.isClosed()) cn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error cerrando conexión: " + ex.getMessage());
        }
    }
}
