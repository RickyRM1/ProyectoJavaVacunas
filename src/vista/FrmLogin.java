package vista;

import modelo.Conexion;
import modelo.SesionUsuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FrmLogin extends JFrame implements ActionListener {

    JTextField txtCorreo;
    JPasswordField txtClave;
    JButton btnIngresar, btnVolver;
    JLabel lblTitulo, lblCorreo, lblClave;
    String tipoUsuario; // ADMIN o USUARIO

    public FrmLogin(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
        initComponents();
    }

    private void initComponents() {
        setTitle("Login - " + tipoUsuario);
        setSize(420, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        lblTitulo = new JLabel("INICIO DE SESIÓN - " + tipoUsuario, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(30, 30, 350, 30);
        add(lblTitulo);

        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(60, 90, 100, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(150, 90, 180, 25);
        add(txtCorreo);

        lblClave = new JLabel("Contraseña:");
        lblClave.setBounds(60, 130, 100, 25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(150, 130, 180, 25);
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(90, 190, 100, 30);
        btnIngresar.setBackground(new Color(72, 61, 139));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnIngresar.addActionListener(this);
        add(btnIngresar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(220, 190, 100, 30);
        btnVolver.setBackground(new Color(169, 169, 169));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.addActionListener(this);
        add(btnVolver);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIngresar) {
            login();
        }
        if (e.getSource() == btnVolver) {
            new Main().setVisible(true);
            dispose();
        }
    }

    private void login() {
        String correo = txtCorreo.getText();
        String clave = new String(txtClave.getPassword());

        if (correo.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        try (Connection cn = Conexion.getConexion()) {
            String sql = "SELECT * FROM usuarios WHERE correo = ? AND clave = ? AND tipo = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, clave);
            ps.setString(3, tipoUsuario);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Guardar datos en la sesión
                SesionUsuario.setIdUsuario(rs.getInt("id"));
                SesionUsuario.setNombre(rs.getString("nombre"));
                SesionUsuario.setTipo(rs.getString("tipo"));
                SesionUsuario.setIdEstablecimiento(rs.getInt("id_establecimiento"));

                JOptionPane.showMessageDialog(this, "Bienvenido " + SesionUsuario.getNombre() + " 👋");

                // Redirigir según tipo de usuario
                if (tipoUsuario.equalsIgnoreCase("ADMIN")) {
                    new FrmPrincipalAdmin().setVisible(true);
                } else {
                    new FrmPrincipalUsuario().setVisible(true);
                }

                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas o tipo de usuario no válido.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en la conexión: " + ex.getMessage());
        }
    }
}
