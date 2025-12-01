
package dao;

import modelo.Conexion;
import modelo.Compra;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    public boolean agregar(Compra c) {
        String sql = "INSERT INTO Compra (id_compra, fecha, id_proveedor) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdCompra());
            ps.setDate(2, new java.sql.Date(c.getFecha().getTime()));
            ps.setInt(3, c.getIdProveedor());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar compra: " + e.getMessage());
            return false;
        }
    }

    public boolean existeIdCompra(int idCompra) {
        String sql = "SELECT COUNT(*) FROM Compra WHERE id_compra=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar ID de compra: " + e.getMessage());
        }
        return false;
    }

    public boolean eliminar(int idCompra) {
        String sql = "DELETE FROM Compra WHERE id_compra=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar compra: " + e.getMessage());
            return false;
        }
    }

    public List<Compra> listar() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM Compra";
        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Compra c = new Compra(
                        rs.getInt("id_compra"),
                        rs.getDate("fecha"),
                        rs.getInt("id_proveedor")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar compras: " + e.getMessage());
        }
        return lista;
    }
}
