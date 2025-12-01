
package dao;

import modelo.Conexion;
import java.sql.*;

public class DetalleCompraDAO {
    public boolean agregarDetalle(int idCompra, int idLote, int cantidad) {
        String sql = "INSERT INTO DetalleCompra (id_compra, id_lote, cantidad) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ps.setInt(2, idLote);
            ps.setInt(3, cantidad);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar detalle de compra: " + e.getMessage());
            return false;
        }
    }
}
