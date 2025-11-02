package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import modelo.Conexion;

public class FrmUsuarios extends JFrame implements ActionListener {

    JLabel lblTitulo, lblNombre, lblCorreo, lblClave, lblTipo, lblEst;
    JTextField txtNombre, txtCorreo;
    JPasswordField txtClave;
    JComboBox<String> cboTipo, cboEstablecimiento;
    JButton btnRegistrar, btnEliminar, btnVolver;
    JTable tabla;
    DefaultTableModel modeloTabla;
    JScrollPane scroll;

    public FrmUsuarios() {
        initComponents();
        cargarEstablecimientos();
        listarUsuarios();
    }

    private void initComponents() {
        setTitle("Gestión de Usuarios");
        setSize(750, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 248, 255));

        lblTitulo = new JLabel("Gestión de Usuarios", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(0, 20, 750, 30);
        lblTitulo.setForeground(new Color(25, 25, 112));
        add(lblTitulo);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 80, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 80, 200, 25);
        add(txtNombre);

        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(50, 120, 100, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(150, 120, 200, 25);
        add(txtCorreo);

        lblClave = new JLabel("Contraseña:");
        lblClave.setBounds(50, 160, 100, 25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(150, 160, 200, 25);
        add(txtClave);

        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(50, 200, 100, 25);
        add(lblTipo);

        cboTipo = new JComboBox<>(new String[]{"ADMIN", "USUARIO"});
        cboTipo.setBounds(150, 200, 200, 25);
        add(cboTipo);

        lblEst = new JLabel("Establecimiento:");
        lblEst.setBounds(50, 240, 120, 25);
        add(lblEst);

        cboEstablecimiento = new JComboBox<>();
        cboEstablecimiento.setBounds(170, 240, 180, 25);
        add(cboEstablecimiento);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(50, 300, 100, 30);
        btnRegistrar.setBackground(new Color(100, 149, 237));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(170, 300, 100, 30);
        btnEliminar.setBackground(new Color(220, 20, 60));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBorderPainted(false);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(290, 300, 100, 30);
        btnVolver.setBackground(new Color(72, 61, 139));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBorderPainted(false);
        btnVolver.addActionListener(this);
        add(btnVolver);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Correo", "Tipo", "Establecimiento"}, 0);
        tabla = new JTable(modeloTabla);
        scroll = new JScrollPane(tabla);
        scroll.setBounds(420, 70, 300, 300);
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
                String sql = "INSERT INTO usuarios (nombre, correo, clave, tipo, id_establecimiento) VALUES (?, ?, ?, ?, ?)";
                var ps = cn.prepareStatement(sql);
                ps.setString(1, txtNombre.getText());
                ps.setString(2, txtCorreo.getText());
                ps.setString(3, new String(txtClave.getPassword()));
                ps.setString(4, cboTipo.getSelectedItem().toString());
                ps.setInt(5, cboEstablecimiento.getSelectedIndex() + 1);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
                listarUsuarios();
                limpiarCampos();
            } else if (e.getSource() == btnEliminar) {
                int fila = tabla.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(this, "Seleccione un usuario");
                    return;
                }
                int id = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
                String sql = "DELETE FROM usuarios WHERE id = ?";
                var ps = cn.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Usuario eliminado");
                listarUsuarios();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void listarUsuarios() {
        modeloTabla.setRowCount(0);
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT u.id, u.nombre, u.correo, u.tipo, e.nombre AS establecimiento " +
                 "FROM usuarios u JOIN establecimientos e ON u.id_establecimiento = e.id")) {
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("tipo"),
                    rs.getString("establecimiento")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar usuarios: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtCorreo.setText("");
        txtClave.setText("");
    }

    private void cargarEstablecimientos() {
        cboEstablecimiento.removeAllItems();
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT nombre FROM establecimientos")) {
            while (rs.next()) {
                cboEstablecimiento.addItem(rs.getString("nombre"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar establecimientos: " + e.getMessage());
        }
    }
}
