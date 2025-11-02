package controlador;

import modelo.Conexion;
import modelo.Establecimiento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CtrlEstablecimientos {

    public boolean guardar(Establecimiento e) {
        String sql = "INSERT INTO establecimientos(nombre, direccion) VALUES(?,?)";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDireccion());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.err.println("Error al guardar establecimiento: " + ex.getMessage());
            return false;
        }
    }

    public List<Establecimiento> listar() {
        List<Establecimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM establecimientos";
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Establecimiento e = new Establecimiento();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setDireccion(rs.getString("direccion"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar establecimientos: " + ex.getMessage());
        }
        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM establecimientos WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error al eliminar establecimiento: " + ex.getMessage());
            return false;
        }
    }

    public boolean actualizar(Establecimiento e) {
        String sql = "UPDATE establecimientos SET nombre=?, direccion=? WHERE id=?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDireccion());
            ps.setInt(3, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error al actualizar establecimiento: " + ex.getMessage());
            return false;
        }
    }
}
