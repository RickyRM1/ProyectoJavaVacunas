package controlador;

import modelo.Conexion;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class ControlConsultaPacientes {

    public DefaultTableModel buscarPaciente(String filtro) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Fecha Nac.");
        modelo.addColumn("Sexo");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Vacuna");
        modelo.addColumn("Dosis");
        modelo.addColumn("Fecha Aplicación");
        modelo.addColumn("Establecimiento");

        String sql = "SELECT p.dni, p.nombre, p.apellido, p.fecha_nacimiento, p.sexo, p.telefono, " +
                     "v.nombre AS vacuna, da.numero_dosis, da.fecha_aplicacion, e.nombre AS establecimiento " +
                     "FROM pacientes p " +
                     "LEFT JOIN dosis_aplicadas da ON p.dni = da.dni_paciente " +
                     "LEFT JOIN vacunas v ON da.id_vacuna = v.id " +
                     "LEFT JOIN establecimientos e ON da.id_establecimiento = e.id " +
                     "WHERE p.dni LIKE ? OR p.nombre LIKE ?";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, "%" + filtro + "%");
            ps.setString(2, "%" + filtro + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("dni"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getDate("fecha_nacimiento"),
                    rs.getString("sexo"),
                    rs.getString("telefono"),
                    rs.getString("vacuna"),
                    rs.getInt("numero_dosis"),
                    rs.getDate("fecha_aplicacion"),
                    rs.getString("establecimiento")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar: " + e.getMessage());
        }
        return modelo;
    }
}
