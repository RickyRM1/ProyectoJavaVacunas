package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {

    JButton btnAdmin, btnUsuario;
    JLabel lblTitulo;

    public Main() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Vacunación - Inicio");
        setSize(500, 350);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 240, 250));

        // Título
        lblTitulo = new JLabel("BIENVENIDO AL SISTEMA DE VACUNACIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setBounds(30, 40, 420, 30);
        lblTitulo.setForeground(new Color(25, 25, 112));
        add(lblTitulo);

        // Botón Usuario
        btnUsuario = new JButton("INGRESAR COMO USUARIO");
        btnUsuario.setBounds(120, 120, 250, 40);
        btnUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnUsuario.setBackground(new Color(100, 149, 237));
        btnUsuario.setForeground(Color.WHITE);
        btnUsuario.setFocusPainted(false);
        btnUsuario.setBorder(BorderFactory.createEmptyBorder());
        btnUsuario.addActionListener(this);
        add(btnUsuario);

        // Botón Admin
        btnAdmin = new JButton("INGRESAR COMO ADMINISTRADOR");
        btnAdmin.setBounds(120, 190, 250, 40);
        btnAdmin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnAdmin.setBackground(new Color(72, 61, 139));
        btnAdmin.setForeground(Color.WHITE);
        btnAdmin.setFocusPainted(false);
        btnAdmin.setBorder(BorderFactory.createEmptyBorder());
        btnAdmin.addActionListener(this);
        add(btnAdmin);

        // Hover
        addHoverEffect(btnUsuario, new Color(65, 105, 225));
        addHoverEffect(btnAdmin, new Color(123, 104, 238));
    }

    private void addHoverEffect(JButton btn, Color hoverColor) {
        Color original = btn.getBackground();
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(original);
                btn.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUsuario) {
            new FrmLogin("USUARIO").setVisible(true);
            dispose();
        }
        if (e.getSource() == btnAdmin) {
            new FrmLogin("ADMIN").setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
