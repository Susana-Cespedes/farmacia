
package vista;

import modelo.Usuario;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class MenuPrincipalFrame extends JFrame {
    private Usuario usuario;

    public MenuPrincipalFrame(Usuario usuario) {
        this.usuario = usuario;
        setTitle("Menú Principal - Sistema Farmacia");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        //Menu Medicamento
        JMenu menuMedicamentos = new JMenu("Medicamentos");
        JMenuItem itemCrudMedicamentos = new JMenuItem("Gestionar Medicamentos");
        itemCrudMedicamentos.addActionListener((ActionEvent e) -> {
            new MedicamentoFrame().setVisible(true);
        });
        menuMedicamentos.add(itemCrudMedicamentos);

        //Menu Proveedores
        JMenu menuProveedores = new JMenu("Proveedores");
        JMenuItem itemCrudProveedores = new JMenuItem("Gestionar Proveedores");
        itemCrudProveedores.addActionListener((ActionEvent e) -> {
            new ProveedorFrame().setVisible(true);
        });
        menuProveedores.add(itemCrudProveedores);


        JMenu menuCompras = new JMenu("Compras");
        JMenuItem itemCrudCompras = new JMenuItem("Gestionar Compras");
        itemCrudCompras.addActionListener((ActionEvent e) -> {
            new CompraFrame().setVisible(true);
        });
        menuCompras.add(itemCrudCompras);

        menuBar.add(menuCompras);
        menuBar.add(menuMedicamentos);
        menuBar.add(menuProveedores);

        setJMenuBar(menuBar);
    }
}
