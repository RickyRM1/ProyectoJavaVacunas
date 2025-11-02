package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrmPrincipalUsuario extends JFrame implements ActionListener {

    private JButton btnPacientes, btnVacunas, btnDosis, btnRecordatorios, btnConsultaPacientes, btnSalir;
    private JLabel lblTitulo;

    public FrmPrincipalUsuario() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Panel Principal - Usuario");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 248, 255)); // azul claro

        // 🩵 Título
        lblTitulo = new JLabel("MENÚ PRINCIPAL - USUARIO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(80, 40, 440, 40);
        add(lblTitulo);

        // Botones principales
        btnPacientes = crearBoton("Gestión de Pacientes", 180, 110, new Color(100, 149, 237));
        btnVacunas = crearBoton("Gestión de Vacunas", 180, 170, new Color(72, 61, 139));
        btnDosis = crearBoton("Registro de Dosis Aplicadas", 180, 230, new Color(65, 105, 225));
        btnRecordatorios = crearBoton("Recordatorios", 180, 290, new Color(70, 130, 180));
        btnConsultaPacientes = crearBoton("Consulta de Pacientes", 180, 350, new Color(106, 90, 205));
        btnSalir = crearBoton("Salir", 180, 410, new Color(205, 92, 92));

        // Agregar al formulario
        add(btnPacientes);
        add(btnVacunas);
        add(btnDosis);
        add(btnRecordatorios);
        add(btnConsultaPacientes);
        add(btnSalir);
    }

    private JButton crearBoton(String texto, int x, int y, Color color) {
        JButton boton = new JButton(texto);
        boton.setBounds(x, y, 250, 40);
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
        Object src = e.getSource();

        if (src == btnPacientes) {
            new FrmPacientes().setVisible(true);
            dispose();
        } else if (src == btnVacunas) {
            new FrmVacunas().setVisible(true);
            dispose();
        } else if (src == btnDosis) {
            new FrmDosisAplicadas().setVisible(true);
            dispose();
        } else if (src == btnRecordatorios) {
            new FrmRecordatorios().setVisible(true);
            dispose();
        } else if (src == btnConsultaPacientes) {
            new FrmConsultaPacientes().setVisible(true);
            dispose();
        } else if (src == btnSalir) {
            new FrmLogin("USUARIO").setVisible(true);
            dispose();
        }
    }
}
