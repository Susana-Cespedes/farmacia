
package vista;

import dao.CompraDAO;
import dao.ProveedorDAO;
import modelo.Compra;
import modelo.Proveedor;
import modelo.Lote;
import dao.LoteDAO;
import dao.DetalleCompraDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AgregarCompraDialog extends JDialog {
    private JTextField txtIdCompra, txtFecha;
    private JComboBox<String> comboProveedor;
    private JTable tablaLotes;
    private DefaultTableModel modeloLotes;
    private JButton btnAgregarLote, btnGuardar, btnCancelar;

    public AgregarCompraDialog(JFrame parent) {
        super(parent, "Registrar Compra", true);
        setSize(700, 400);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        // Panel superior: datos de la compra
        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 10));
        panelDatos.add(new JLabel("ID Compra:"));
        txtIdCompra = new JTextField();
        panelDatos.add(txtIdCompra);

        panelDatos.add(new JLabel("Fecha (yyyy-MM-dd):"));
        txtFecha = new JTextField();
        panelDatos.add(txtFecha);

        panelDatos.add(new JLabel("Proveedor:"));
        comboProveedor = new JComboBox<>();
        cargarProveedores();
        panelDatos.add(comboProveedor);

        add(panelDatos, BorderLayout.NORTH);

        // Tabla para lotes
        modeloLotes = new DefaultTableModel(new String[]{"ID Lote", "Medicamento", "Fecha Caducidad", "Cantidad"}, 0);
        tablaLotes = new JTable(modeloLotes);
        tablaLotes.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(crearComboMedicamentos()));
        add(new JScrollPane(tablaLotes), BorderLayout.CENTER);

        // Panel inferior: botones
        JPanel panelBotones = new JPanel();
        btnAgregarLote = new JButton("Agregar Lote");
        btnGuardar = new JButton("Guardar Compra");
        btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnAgregarLote);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        // Acción para agregar fila en la tabla
        btnAgregarLote.addActionListener((ActionEvent e) -> {
            modeloLotes.addRow(new Object[]{"", "", "", ""});
        });

        // Acción para guardar la compra


        btnGuardar.addActionListener((ActionEvent e) -> {
            if (validarCompra()) {
                try {
                    int idCompra = Integer.parseInt(txtIdCompra.getText());
                    Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(txtFecha.getText());
                    String proveedorSeleccionado = (String) comboProveedor.getSelectedItem();
                    int idProveedor = Integer.parseInt(proveedorSeleccionado.split(" - ")[0]);

                    Compra compra = new Compra(idCompra, fecha, idProveedor);
                    CompraDAO daoCompra = new CompraDAO();

                    if (daoCompra.existeIdCompra(idCompra)) {
                        JOptionPane.showMessageDialog(this, "El ID de compra ya existe. Ingrese otro.");
                        return;
                    }

                    if (daoCompra.agregar(compra)) {
                        LoteDAO loteDAO = new LoteDAO();
                        DetalleCompraDAO detalleDAO = new DetalleCompraDAO();

                        for (int i = 0; i < modeloLotes.getRowCount(); i++) {
                            String idLoteStr = (String) modeloLotes.getValueAt(i, 0);
                            //String idMedicamentoStr = (String) modeloLotes.getValueAt(i, 1);
                            String idMedicamentoStr = modeloLotes.getValueAt(i, 1).toString();
                            String fechaCadStr = (String) modeloLotes.getValueAt(i, 2);
                            String cantidadStr = (String) modeloLotes.getValueAt(i, 3);

                            if (idLoteStr.isEmpty() || idMedicamentoStr.isEmpty() || fechaCadStr.isEmpty() || cantidadStr.isEmpty()) {
                                JOptionPane.showMessageDialog(this, "Complete todos los campos en la fila " + (i + 1));
                                return;
                            }

                            int idLote = Integer.parseInt(idLoteStr);
                            //int idMedicamento = Integer.parseInt(idMedicamentoStr);
                            int idMedicamento = Integer.parseInt(idMedicamentoStr.split(" - ")[0]);
                            Date fechaCaducidad = new SimpleDateFormat("yyyy-MM-dd").parse(fechaCadStr);
                            int cantidad = Integer.parseInt(cantidadStr);


                            if (loteDAO.existeIdLote(idLote)) {
                                JOptionPane.showMessageDialog(this, "El ID de lote " + idLote + " ya existe. Corrija la fila " + (i + 1));
                                return;
                            }


                            // Insertar lote
                            Lote lote = new Lote(idLote, idMedicamento, fechaCaducidad, cantidad);
                            loteDAO.agregarLote(lote);

                            // Insertar detalle
                            detalleDAO.agregarDetalle(idCompra, idLote, cantidad);
                        }

                        JOptionPane.showMessageDialog(this, "Compra y lotes registrados correctamente");
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al registrar compra");
                    }
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto (use yyyy-MM-dd)");
                }
            }
        });



        btnCancelar.addActionListener(e -> dispose());
    }


    private JComboBox<String> crearComboMedicamentos() {
        JComboBox<String> combo = new JComboBox<>();
        try {
            java.sql.Connection con = modelo.Conexion.getConexion();
            java.sql.Statement st = con.createStatement();
            java.sql.ResultSet rs = st.executeQuery("SELECT id_medicamento, nombre FROM Medicamento");
            while (rs.next()) {
                combo.addItem(rs.getInt("id_medicamento") + " - " + rs.getString("nombre"));
            }
        } catch (Exception e) {
            System.err.println("Error al cargar medicamentos: " + e.getMessage());
        }
        return combo;
    }


    private void cargarProveedores() {
        ProveedorDAO dao = new ProveedorDAO();
        List<Proveedor> lista = dao.listar();
        for (Proveedor p : lista) {
            comboProveedor.addItem(p.getIdProveedor() + " - " + p.getNombre());
        }
    }

    private boolean validarCompra() {
        if (txtIdCompra.getText().isEmpty() || txtFecha.getText().isEmpty() || comboProveedor.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return false;
        }
        try {
            Integer.parseInt(txtIdCompra.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número");
            return false;
        }
        return true;
    }
}
