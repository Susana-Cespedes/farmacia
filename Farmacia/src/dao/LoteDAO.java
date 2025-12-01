
package dao;

import modelo.Conexion;
import modelo.Lote;
import java.sql.*;

public class LoteDAO {
    public boolean agregarLote(Lote lote) {
        String sql = "INSERT INTO Lote (id_lote, id_medicamento, fecha_caducidad, cantidad) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lote.getIdLote());
            ps.setInt(2, lote.getIdMedicamento());
            ps.setDate(3, new java.sql.Date(lote.getFechaCaducidad().getTime()));
            ps.setInt(4, lote.getCantidad());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar lote: " + e.getMessage());
            return false;
        }
    }

    public boolean existeIdLote(int idLote) {
        String sql = "SELECT COUNT(*) FROM Lote WHERE id_lote=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idLote);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar ID de lote: " + e.getMessage());
        }
        return false;
    }
}
