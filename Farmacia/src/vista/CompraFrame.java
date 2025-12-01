
package vista;

import dao.CompraDAO;
import modelo.Compra;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class CompraFrame extends JFrame {
    private JTable tablaCompras;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregar, btnEliminar, btnActualizar;

    public CompraFrame() {
        setTitle("Gestión de Compras");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha", "Proveedor"}, 0);
        tablaCompras = new JTable(modeloTabla);
        add(new JScrollPane(tablaCompras), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener((ActionEvent e) -> cargarCompras());


        btnAgregar.addActionListener((ActionEvent e) -> {
            AgregarCompraDialog dialog = new AgregarCompraDialog(this);
            dialog.setVisible(true);
            cargarCompras(); // Actualiza la tabla después de agregar
        });


        cargarCompras();
    }

    private void cargarCompras() {
        modeloTabla.setRowCount(0);
        CompraDAO dao = new CompraDAO();
        List<Compra> lista = dao.listar();
        for (Compra c : lista) {
            modeloTabla.addRow(new Object[]{c.getIdCompra(), c.getFecha(), c.getIdProveedor()});
        }
    }
}
