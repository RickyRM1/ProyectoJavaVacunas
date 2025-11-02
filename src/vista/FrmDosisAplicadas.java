package vista;

import controlador.CtrlDosis;
import modelo.DosisAplicada;
import modelo.Conexion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;

public class FrmDosisAplicadas extends JFrame implements ActionListener {

    JTextField txtDni, txtFecha, txtNumDosis, txtObs;
    JComboBox<String> cboVacuna;
    JButton btnRegistrar, btnEliminar, btnActualizar, btnVolver;
    JTable tabla;
    DefaultTableModel modelo;

    public FrmDosisAplicadas() {
        initComponents();
        cargarVacunas();
        listar();
    }

    private void initComponents() {
        setTitle("Registro de Dosis Aplicadas");
        setSize(950, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel lblTitulo = new JLabel("REGISTRO DE DOSIS APLICADAS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(250, 20, 400, 30);
        add(lblTitulo);

        JLabel lblDni = new JLabel("DNI Paciente:");
        lblDni.setBounds(50, 80, 100, 25);
        add(lblDni);
        txtDni = new JTextField();
        txtDni.setBounds(160, 80, 150, 25);
        add(txtDni);

        JLabel lblVacuna = new JLabel("Vacuna:");
        lblVacuna.setBounds(50, 115, 100, 25);
        add(lblVacuna);
        cboVacuna = new JComboBox<>();
        cboVacuna.setBounds(160, 115, 150, 25);
        add(cboVacuna);

        JLabel lblFecha = new JLabel("Fecha Aplicación:");
        lblFecha.setBounds(50, 150, 120, 25);
        add(lblFecha);
        txtFecha = new JTextField("YYYY-MM-DD");
        txtFecha.setBounds(160, 150, 150, 25);
        add(txtFecha);

        JLabel lblNum = new JLabel("N° Dosis:");
        lblNum.setBounds(50, 185, 100, 25);
        add(lblNum);
        txtNumDosis = new JTextField();
        txtNumDosis.setBounds(160, 185, 150, 25);
        add(txtNumDosis);

        JLabel lblObs = new JLabel("Observaciones:");
        lblObs.setBounds(50, 220, 100, 25);
        add(lblObs);
        txtObs = new JTextField();
        txtObs.setBounds(160, 220, 200, 25);
        add(txtObs);

        btnRegistrar = crearBoton("Registrar", 400, 80, new Color(100, 149, 237));
        btnEliminar = crearBoton("Eliminar", 400, 120, new Color(178, 34, 34));
        btnActualizar = crearBoton("Actualizar", 400, 160, new Color(72, 61, 139));
        btnVolver = crearBoton("Volver", 400, 200, new Color(169, 169, 169));

        add(btnRegistrar);
        add(btnEliminar);
        add(btnActualizar);
        add(btnVolver);

        modelo = new DefaultTableModel(new String[]{
            "ID", "DNI", "Vacuna", "Fecha", "N° Dosis", "Observaciones"
        }, 0);

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(50, 280, 850, 200);
        add(scroll);
    }

    private JButton crearBoton(String texto, int x, int y, Color color) {
        JButton b = new JButton(texto);
        b.setBounds(x, y, 150, 30);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        return b;
    }

    private void cargarVacunas() {
        try (Connection cn = Conexion.getConexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT nombre FROM vacunas")) {
            while (rs.next()) {
                cboVacuna.addItem(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando vacunas: " + e.getMessage());
        }
    }

    private void listar() {
        modelo.setRowCount(0);
        List<DosisAplicada> lista = CtrlDosis.listar();
        for (DosisAplicada d : lista) {
            modelo.addRow(new Object[]{
                d.getId(), d.getDniPaciente(), d.getVacuna(),
                d.getFechaAplicacion(), d.getNumeroDosis(), d.getObservaciones()
            });
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            DosisAplicada d = new DosisAplicada();
            d.setDniPaciente(txtDni.getText());
            d.setVacuna(cboVacuna.getSelectedItem().toString());
            d.setFechaAplicacion(txtFecha.getText());
            d.setNumeroDosis(Integer.parseInt(txtNumDosis.getText()));
            d.setObservaciones(txtObs.getText());
            CtrlDosis.registrar(d);
            listar();
        }
        if (e.getSource() == btnEliminar) {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                int id = (int) modelo.getValueAt(fila, 0);
                CtrlDosis.eliminar(id);
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una fila.");
            }
        }
        if (e.getSource() == btnActualizar) listar();
        if (e.getSource() == btnVolver) {
            new FrmPrincipalUsuario().setVisible(true);
            dispose();
        }
    }
}
