package controlador;

import modelo.Conexion;
import modelo.Vacuna;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CtrlVacunas {

    public static boolean registrarVacuna(Vacuna v) {
        String sql = "INSERT INTO vacunas (codigo, nombre, fabricante, tipo, dosis_requeridas) VALUES (?,?,?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, v.getCodigo());
            ps.setString(2, v.getNombre());
            ps.setString(3, v.getFabricante());
            ps.setString(4, v.getTipo());
            ps.setInt(5, v.getDosisRequeridas());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar vacuna: " + e.getMessage());
            return false;
        }
    }

    public static List<Vacuna> listarVacunas() {
        List<Vacuna> lista = new ArrayList<>();
        String sql = "SELECT * FROM vacunas ORDER BY id DESC";
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Vacuna v = new Vacuna();
                v.setId(rs.getInt("id"));
                v.setCodigo(rs.getString("codigo"));
                v.setNombre(rs.getString("nombre"));
                v.setFabricante(rs.getString("fabricante"));
                v.setTipo(rs.getString("tipo"));
                v.setDosisRequeridas(rs.getInt("dosis_requeridas"));
                lista.add(v);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar vacunas: " + e.getMessage());
        }
        return lista;
    }

    public static boolean eliminarVacuna(int id) {
        String sql = "DELETE FROM vacunas WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar vacuna: " + e.getMessage());
            return false;
        }
    }
}
