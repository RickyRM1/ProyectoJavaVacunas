package vista;

import modelo.Vacuna;
import controlador.CtrlVacunas;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class FrmVacunas extends JFrame implements ActionListener {

    private JTextField txtCodigo, txtNombre, txtFabricante, txtTipo, txtDosis;
    private JButton btnRegistrar, btnEliminar, btnLimpiar, btnVolver;
    private JTable tabla;
    private DefaultTableModel modelo;

    public FrmVacunas() {
        initComponents();
        listar();
    }

    private void initComponents() {
        setTitle("Gestión de Vacunas");
        setSize(850, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel lblTitulo = new JLabel("GESTIÓN DE VACUNAS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(250, 10, 400, 30);
        add(lblTitulo);

        JLabel[] labels = {
            new JLabel("Código:"), new JLabel("Nombre:"), new JLabel("Fabricante:"),
            new JLabel("Tipo:"), new JLabel("Dosis requeridas:")
        };

        int y = 60;
        for (JLabel lbl : labels) {
            lbl.setBounds(30, y, 150, 25);
            add(lbl);
            y += 35;
        }

        txtCodigo = new JTextField(); txtNombre = new JTextField();
        txtFabricante = new JTextField(); txtTipo = new JTextField();
        txtDosis = new JTextField();

        JTextField[] fields = {txtCodigo, txtNombre, txtFabricante, txtTipo, txtDosis};
        y = 60;
        for (JTextField t : fields) {
            t.setBounds(180, y, 200, 25);
            add(t);
            y += 35;
        }

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(420, 60, 120, 30);
        btnRegistrar.setBackground(new Color(100, 149, 237));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(420, 100, 120, 30);
        btnEliminar.setBackground(new Color(220, 20, 60));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(420, 140, 120, 30);
        btnLimpiar.setBackground(new Color(70, 130, 180));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(420, 180, 120, 30);
        btnVolver.setBackground(new Color(169, 169, 169));
        btnVolver.addActionListener(this);
        add(btnVolver);

        modelo = new DefaultTableModel(new String[]{
            "ID", "Código", "Nombre", "Fabricante", "Tipo", "Dosis requeridas"
        }, 0);

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 240, 770, 200);
        add(scroll);
    }

    private void listar() {
        modelo.setRowCount(0);
        List<Vacuna> lista = CtrlVacunas.listarVacunas();
        for (Vacuna v : lista) {
            modelo.addRow(new Object[]{
                v.getId(), v.getCodigo(), v.getNombre(),
                v.getFabricante(), v.getTipo(), v.getDosisRequeridas()
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtFabricante.setText("");
        txtTipo.setText("");
        txtDosis.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            try {
                Vacuna v = new Vacuna(
                    txtCodigo.getText(),
                    txtNombre.getText(),
                    txtFabricante.getText(),
                    txtTipo.getText(),
                    Integer.parseInt(txtDosis.getText())
                );
                if (CtrlVacunas.registrarVacuna(v)) {
                    JOptionPane.showMessageDialog(this, "Vacuna registrada con éxito");
                    listar();
                    limpiarCampos();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido para dosis");
            }
        }

        if (e.getSource() == btnEliminar) {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                int id = (int) modelo.getValueAt(fila, 0);
                if (CtrlVacunas.eliminarVacuna(id)) {
                    JOptionPane.showMessageDialog(this, "Vacuna eliminada");
                    listar();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una vacuna");
            }
        }

        if (e.getSource() == btnLimpiar) limpiarCampos();

        if (e.getSource() == btnVolver) {
            new FrmPrincipalUsuario().setVisible(true);
            dispose();
        }
    }
}
