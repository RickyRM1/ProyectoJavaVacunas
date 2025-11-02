package vista;

import controlador.CtrlRecordatorio;
import modelo.Recordatorio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class FrmRecordatorios extends JFrame implements ActionListener {

    JTextField txtDni, txtVacuna, txtFecha, txtMensaje;
    JComboBox<String> cboEstado;
    JButton btnRegistrar, btnEliminar, btnSimular, btnActualizar, btnVolver;
    JTable tabla;
    DefaultTableModel modelo;

    public FrmRecordatorios() {
        initComponents();
        listar();
    }

    private void initComponents() {
        setTitle("Gestión de Recordatorios");
        setSize(950, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel lblTitulo = new JLabel("GESTIÓN DE RECORDATORIOS", SwingConstants.CENTER);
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
        txtVacuna = new JTextField();
        txtVacuna.setBounds(160, 115, 150, 25);
        add(txtVacuna);

        JLabel lblFecha = new JLabel("Fecha Próxima:");
        lblFecha.setBounds(50, 150, 100, 25);
        add(lblFecha);
        txtFecha = new JTextField("YYYY-MM-DD");
        txtFecha.setBounds(160, 150, 150, 25);
        add(txtFecha);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(50, 185, 100, 25);
        add(lblEstado);
        cboEstado = new JComboBox<>(new String[]{"PENDIENTE", "ENVIADO"});
        cboEstado.setBounds(160, 185, 150, 25);
        add(cboEstado);

        JLabel lblMensaje = new JLabel("Mensaje:");
        lblMensaje.setBounds(50, 220, 100, 25);
        add(lblMensaje);
        txtMensaje = new JTextField();
        txtMensaje.setBounds(160, 220, 200, 25);
        add(txtMensaje);

        btnRegistrar = crearBoton("Registrar", 400, 80, new Color(100, 149, 237));
        btnActualizar = crearBoton("Actualizar", 400, 120, new Color(72, 61, 139));
        btnEliminar = crearBoton("Eliminar", 400, 160, new Color(178, 34, 34));
        btnSimular = crearBoton("Simular Envío", 400, 200, new Color(46, 139, 87));
        btnVolver = crearBoton("Volver", 400, 240, new Color(169, 169, 169));

        add(btnRegistrar);
        add(btnActualizar);
        add(btnEliminar);
        add(btnSimular);
        add(btnVolver);

        modelo = new DefaultTableModel(new String[]{
            "ID", "DNI", "Vacuna", "Fecha Próxima", "Estado", "Mensaje"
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

    private void listar() {
        modelo.setRowCount(0);
        List<Recordatorio> lista = CtrlRecordatorio.listar();
        for (Recordatorio r : lista) {
            modelo.addRow(new Object[]{
                r.getId(), r.getDniPaciente(), r.getVacuna(),
                r.getFechaProxima(), r.getEstado(), r.getMensaje()
            });
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            Recordatorio r = new Recordatorio();
            r.setDniPaciente(txtDni.getText());
            r.setVacuna(txtVacuna.getText());
            r.setFechaProxima(txtFecha.getText());
            r.setEstado(cboEstado.getSelectedItem().toString());
            r.setMensaje(txtMensaje.getText());
            CtrlRecordatorio.registrar(r);
            listar();
        }
        if (e.getSource() == btnEliminar) {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                int id = (int) modelo.getValueAt(fila, 0);
                CtrlRecordatorio.eliminar(id);
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un recordatorio.");
            }
        }
        if (e.getSource() == btnActualizar) listar();
        if (e.getSource() == btnSimular) {
            CtrlRecordatorio.simularEnvio();
            listar();
        }
        if (e.getSource() == btnVolver) {
            new FrmPrincipalUsuario().setVisible(true);
            dispose();
        }
    }
}
