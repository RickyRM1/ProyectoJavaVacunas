package controlador;

import modelo.Conexion;
import modelo.DosisAplicada;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CtrlDosis {

    public static List<DosisAplicada> listar() {
        List<DosisAplicada> lista = new ArrayList<>();
        String sql = "SELECT * FROM dosis_aplicadas ORDER BY fecha_aplicacion DESC";

        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                DosisAplicada d = new DosisAplicada(
                    rs.getInt("id"),
                    rs.getString("dni_paciente"),
                    rs.getString("vacuna"),
                    rs.getString("fecha_aplicacion"),
                    rs.getInt("numero_dosis"),
                    rs.getString("observaciones")
                );
                lista.add(d);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar dosis: " + e.getMessage());
        }
        return lista;
    }

    public static void registrar(DosisAplicada d) {
        String sql = "INSERT INTO dosis_aplicadas(dni_paciente, vacuna, fecha_aplicacion, numero_dosis, observaciones) VALUES (?,?,?,?,?)";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, d.getDniPaciente());
            ps.setString(2, d.getVacuna());
            ps.setString(3, d.getFechaAplicacion());
            ps.setInt(4, d.getNumeroDosis());
            ps.setString(5, d.getObservaciones());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Dosis registrada correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage());
        }
    }

    public static void eliminar(int id) {
        String sql = "DELETE FROM dosis_aplicadas WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Dosis eliminada correctamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}
