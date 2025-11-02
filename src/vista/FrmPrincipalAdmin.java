package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrmPrincipalAdmin extends JFrame implements ActionListener {

    private JButton btnUsuarios, btnEstablecimientos, btnSalir;
    private JLabel lblTitulo;

    public FrmPrincipalAdmin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Panel Principal - Administrador");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 248, 255));

        lblTitulo = new JLabel("MENÚ ADMINISTRADOR", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(70, 40, 350, 40);
        add(lblTitulo);

        btnUsuarios = crearBoton("Gestionar Usuarios", 150, 120, new Color(72, 61, 139));
        btnEstablecimientos = crearBoton("Gestionar Establecimientos", 150, 180, new Color(70, 130, 180));
        btnSalir = crearBoton("Salir", 150, 240, new Color(205, 92, 92));

        add(btnUsuarios);
        add(btnEstablecimientos);
        add(btnSalir);
    }

    private JButton crearBoton(String texto, int x, int y, Color color) {
        JButton boton = new JButton(texto);
        boton.setBounds(x, y, 200, 40);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder());
        addHoverEffect(boton, color.darker());
        boton.addActionListener(this);
        return boton;
    }

    private void addHoverEffect(JButton boton, Color hoverColor) {
        Color original = boton.getBackground();
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(hoverColor);
                boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(original);
                boton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUsuarios) {
            new FrmUsuarios().setVisible(true);
            dispose();
        } else if (e.getSource() == btnEstablecimientos) {
            new FrmEstablecimientos().setVisible(true);
            dispose();
        } else if (e.getSource() == btnSalir) {
            new FrmLogin("ADMIN").setVisible(true);
            dispose();
        }
    }
}
