package vista;

import controlador.ControlConsultaPacientes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrmConsultaPacientes extends JFrame implements ActionListener {

    JTextField txtBuscar;
    JButton btnBuscar, btnLimpiar, btnVolver;
    JTable tabla;
    JScrollPane scroll;
    ControlConsultaPacientes controlador;

    public FrmConsultaPacientes() {
        controlador = new ControlConsultaPacientes();
        initComponents();
    }

    private void initComponents() {
        setTitle("Consulta de Pacientes");
        setSize(950, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblTitulo = new JLabel("🔍 CONSULTA DE PACIENTES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(0, 20, 950, 30);
        add(lblTitulo);

        JLabel lblBuscar = new JLabel("Buscar (DNI o Nombre):");
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBuscar.setBounds(40, 70, 180, 30);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(210, 70, 300, 30);
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        add(txtBuscar);

        btnBuscar = crearBoton("Buscar", 530, 70, new Color(100, 149, 237));
        btnLimpiar = crearBoton("Limpiar", 640, 70, new Color(72, 61, 139));
        btnVolver = crearBoton("Volver", 750, 70, new Color(105, 105, 105));

        add(btnBuscar);
        add(btnLimpiar);
        add(btnVolver);

        tabla = new JTable();
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(25);
        scroll = new JScrollPane(tabla);
        scroll.setBounds(40, 130, 860, 300);
        add(scroll);
    }

    private JButton crearBoton(String texto, int x, int y, Color color) {
        JButton boton = new JButton(texto);
        boton.setBounds(x, y, 100, 30);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setBorder(BorderFactory.createEmptyBorder());
        boton.setFocusPainted(false);
        addHoverEffect(boton, color.darker());
        boton.addActionListener(this);
        return boton;
    }

    private void addHoverEffect(JButton boton, Color hoverColor) {
        Color original = boton.getBackground();
        boton.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { boton.setBackground(hoverColor); }
            @Override public void mouseExited(MouseEvent e) { boton.setBackground(original); }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBuscar) {
            String filtro = txtBuscar.getText().trim();
            if (filtro.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un DNI o nombre para buscar.");
                return;
            }
            tabla.setModel(controlador.buscarPaciente(filtro));
        } else if (e.getSource() == btnLimpiar) {
            txtBuscar.setText("");
            tabla.setModel(new javax.swing.table.DefaultTableModel());
        } else if (e.getSource() == btnVolver) {
            new FrmPrincipalUsuario().setVisible(true);
            dispose();
        }
    }
}
