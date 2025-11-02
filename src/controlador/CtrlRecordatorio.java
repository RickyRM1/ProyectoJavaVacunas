package controlador;

import modelo.Conexion;
import modelo.Recordatorio;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CtrlRecordatorio {

    public static List<Recordatorio> listar() {
        List<Recordatorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM recordatorios ORDER BY fecha_proxima ASC";

        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Recordatorio r = new Recordatorio(
                    rs.getInt("id"),
                    rs.getString("dni_paciente"),
                    rs.getString("vacuna"),
                    rs.getString("fecha_proxima"),
                    rs.getString("estado"),
                    rs.getString("mensaje")
                );
                lista.add(r);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar recordatorios: " + e.getMessage());
        }
        return lista;
    }

    public static void registrar(Recordatorio r) {
        String sql = "INSERT INTO recordatorios(dni_paciente, vacuna, fecha_proxima, estado, mensaje) VALUES (?,?,?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, r.getDniPaciente());
            ps.setString(2, r.getVacuna());
            ps.setString(3, r.getFechaProxima());
            ps.setString(4, r.getEstado());
            ps.setString(5, r.getMensaje());
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage());
        }
    }

    public static void simularEnvio() {
        String hoy = LocalDate.now().toString();
        String sql = "UPDATE recordatorios SET estado='ENVIADO' WHERE fecha_proxima <= ? AND estado='PENDIENTE'";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, hoy);
            int enviados = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Se han simulado " + enviados + " recordatorios enviados automáticamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en la simulación: " + e.getMessage());
        }
    }

    public static void eliminar(int id) {
        String sql = "DELETE FROM recordatorios WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Recordatorio eliminado.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}
