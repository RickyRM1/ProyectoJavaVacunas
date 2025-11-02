package vista;

import controlador.CtrlPacientes;
import modelo.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class FrmPacientes extends JFrame implements ActionListener {

    JTextField txtDni, txtNombres, txtApellidos, txtFecha, txtDireccion, txtTelefono;
    JComboBox<String> cboSexo;
    JButton btnRegistrar, btnEliminar, btnActualizar, btnVolver;
    JTable tabla;
    DefaultTableModel modelo;

    public FrmPacientes() {
        initComponents();
        listarPacientes();
    }

    private void initComponents() {
        setTitle("Gestión de Pacientes");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblTitulo = new JLabel("GESTIÓN DE PACIENTES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(0, 20, 1000, 30);
        add(lblTitulo);

        // Etiquetas y campos
        int xLbl = 40, xTxt = 180, anchoLbl = 130, anchoTxt = 200, alto = 25, espacio = 40;
        int y = 80;

        JLabel lblDni = new JLabel("DNI:");
        lblDni.setBounds(xLbl, y, anchoLbl, alto);
        add(lblDni);
        txtDni = new JTextField();
        txtDni.setBounds(xTxt, y, anchoTxt, alto);
        add(txtDni);
        y += espacio;

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setBounds(xLbl, y, anchoLbl, alto);
        add(lblNombres);
        txtNombres = new JTextField();
        txtNombres.setBounds(xTxt, y, anchoTxt, alto);
        add(txtNombres);
        y += espacio;

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(xLbl, y, anchoLbl, alto);
        add(lblApellidos);
        txtApellidos = new JTextField();
        txtApellidos.setBounds(xTxt, y, anchoTxt, alto);
        add(txtApellidos);
        y += espacio;

        JLabel lblFecha = new JLabel("Fecha de Nacimiento:");
        lblFecha.setBounds(xLbl, y, anchoLbl + 40, alto);
        add(lblFecha);
        txtFecha = new JTextField("YYYY-MM-DD");
        txtFecha.setBounds(xTxt + 40, y, anchoTxt, alto);
        add(txtFecha);
        y += espacio;

        JLabel lblSexo = new JLabel("Sexo:");
        lblSexo.setBounds(xLbl, y, anchoLbl, alto);
        add(lblSexo);
        cboSexo = new JComboBox<>(new String[]{"M", "F"});
        cboSexo.setBounds(xTxt, y, anchoTxt, alto);
        add(cboSexo);
        y += espacio;

        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(xLbl, y, anchoLbl, alto);
        add(lblDireccion);
        txtDireccion = new JTextField();
        txtDireccion.setBounds(xTxt, y, anchoTxt, alto);
        add(txtDireccion);
        y += espacio;

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(xLbl, y, anchoLbl, alto);
        add(lblTelefono);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(xTxt, y, anchoTxt, alto);
        add(txtTelefono);

        // 🔹 Botones
        btnRegistrar = crearBoton("Registrar", 450, 100, new Color(100, 149, 237));
        btnEliminar = crearBoton("Eliminar", 450, 150, new Color(178, 34, 34));
        btnActualizar = crearBoton("Actualizar", 450, 200, new Color(72, 61, 139));
        btnVolver = crearBoton("Volver", 450, 250, new Color(169, 169, 169));

        add(btnRegistrar);
        add(btnEliminar);
        add(btnActualizar);
        add(btnVolver);

        // 🔹 Tabla (más abajo, sin solaparse)
        modelo = new DefaultTableModel(
                new String[]{"ID", "DNI", "Nombres", "Apellidos", "F. Nacimiento", "Sexo", "Dirección", "Teléfono"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(40, 350, 900, 180);
        add(scroll);
    }

    private JButton crearBoton(String texto, int x, int y, Color color) {
        JButton b = new JButton(texto);
        b.setBounds(x, y, 150, 35);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBorder(BorderFactory.createEmptyBorder());
        b.addActionListener(this);
        return b;
    }

    private void listarPacientes() {
        modelo.setRowCount(0);
        List<Paciente> lista = CtrlPacientes.listarPacientes();
        for (Paciente p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(), p.getDni(), p.getNombres(), p.getApellidos(),
                    p.getFechaNacimiento(), p.getSexo(), p.getDireccion(), p.getTelefono()
            });
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            Paciente p = new Paciente();
            p.setDni(txtDni.getText());
            p.setNombres(txtNombres.getText());
            p.setApellidos(txtApellidos.getText());
            p.setFechaNacimiento(txtFecha.getText());
            p.setSexo(cboSexo.getSelectedItem().toString());
            p.setDireccion(txtDireccion.getText());
            p.setTelefono(txtTelefono.getText());

            if (CtrlPacientes.registrarPaciente(p)) {
                JOptionPane.showMessageDialog(this, "Paciente registrado correctamente.");
                listarPacientes();
            }
        }
        if (e.getSource() == btnEliminar) {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                int id = (int) modelo.getValueAt(fila, 0);
                if (CtrlPacientes.eliminarPaciente(id)) {
                    JOptionPane.showMessageDialog(this, "Paciente eliminado.");
                    listarPacientes();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un paciente para eliminar.");
            }
        }
        if (e.getSource() == btnActualizar) listarPacientes();
        if (e.getSource() == btnVolver) {
            new FrmPrincipalUsuario().setVisible(true);
            dispose();
        }
    }
}
