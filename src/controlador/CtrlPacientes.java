package controlador;

import modelo.Conexion;
import modelo.Paciente;
import modelo.SesionUsuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CtrlPacientes {

    // 🔹 Registrar paciente vinculado al establecimiento del usuario logueado
    public static boolean registrarPaciente(Paciente p) {
        String sql = "INSERT INTO pacientes (dni, nombres, apellidos, fecha_nacimiento, sexo, direccion, telefono, id_establecimiento) VALUES (?,?,?,?,?,?,?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, p.getDni());
            ps.setString(2, p.getNombres());
            ps.setString(3, p.getApellidos());
            ps.setString(4, p.getFechaNacimiento());
            ps.setString(5, p.getSexo());
            ps.setString(6, p.getDireccion());
            ps.setString(7, p.getTelefono());
            ps.setInt(8, SesionUsuario.getIdEstablecimiento());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar paciente: " + e.getMessage());
            return false;
        }
    }

    // 🔹 Listar solo los pacientes del establecimiento actual
    public static List<Paciente> listarPacientes() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes WHERE id_establecimiento = ? ORDER BY id DESC";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, SesionUsuario.getIdEstablecimiento());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Paciente p = new Paciente();
                p.setId(rs.getInt("id"));
                p.setDni(rs.getString("dni"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidos(rs.getString("apellidos"));
                p.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                p.setSexo(rs.getString("sexo"));
                p.setDireccion(rs.getString("direccion"));
                p.setTelefono(rs.getString("telefono"));
                lista.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar pacientes: " + e.getMessage());
        }
        return lista;
    }

    // 🔹 Eliminar paciente
    public static boolean eliminarPaciente(int id) {
        String sql = "DELETE FROM pacientes WHERE id=? AND id_establecimiento=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, SesionUsuario.getIdEstablecimiento());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar paciente: " + e.getMessage());
            return false;
        }
    }
}
