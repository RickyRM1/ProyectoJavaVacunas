package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import modelo.Conexion;

public class FrmEstablecimientos extends JFrame implements ActionListener {

    JLabel lblTitulo, lblNombre, lblDireccion;
    JTextField txtNombre, txtDireccion;
    JButton btnRegistrar, btnEliminar, btnVolver;
    JTable tabla;
    DefaultTableModel modeloTabla;
    JScrollPane scroll;

    public FrmEstablecimientos() {
        initComponents();
        listarEstablecimientos();
    }

    private void initComponents() {
        setTitle("Gestión de Establecimientos");
        setSize(700, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 248, 255));

        lblTitulo = new JLabel("Gestión de Establecimientos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(0, 20, 700, 30);
        lblTitulo.setForeground(new Color(25, 25, 112));
        add(lblTitulo);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 80, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 80, 200, 25);
        add(txtNombre);

        lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(50, 120, 100, 25);
        add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(150, 120, 200, 25);
        add(txtDireccion);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(50, 170, 100, 30);
        btnRegistrar.setBackground(new Color(100, 149, 237));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(170, 170, 100, 30);
        btnEliminar.setBackground(new Color(220, 20, 60));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBorderPainted(false);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(290, 170, 100, 30);
        btnVolver.setBackground(new Color(72, 61, 139));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBorderPainted(false);
        btnVolver.addActionListener(this);
        add(btnVolver);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Dirección"}, 0);
        tabla = new JTable(modeloTabla);
        scroll = new JScrollPane(tabla);
        scroll.setBounds(380, 70, 280, 300);
        add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnVolver) {
            new FrmPrincipalAdmin().setVisible(true);
            dispose();
            return;
        }

        try (Connection cn = Conexion.getConexion()) {
            if (e.getSource() == btnRegistrar) {
                String sql = "INSERT INTO establecimientos (nombre, direccion) VALUES (?, ?)";
                var ps = cn.prepareStatement(sql);
                ps.setString(1, txtNombre.getText());
                ps.setString(2, txtDireccion.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Establecimiento registrado correctamente");
                listarEstablecimientos();
                limpiarCampos();
            } else if (e.getSource() == btnEliminar) {
                int fila = tabla.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(this, "Seleccione un establecimiento");
                    return;
                }
                int id = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
                String sql = "DELETE FROM establecimientos WHERE id = ?";
                var ps = cn.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Establecimiento eliminado");
                listarEstablecimientos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void listarEstablecimientos() {
        modeloTabla.setRowCount(0);
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM establecimientos")) {
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("direccion")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtDireccion.setText("");
    }
}
