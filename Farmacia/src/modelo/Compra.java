
package modelo;

import java.util.Date;

public class Compra {
    private int idCompra;
    private Date fecha;
    private int idProveedor;

    public Compra() {}

    public Compra(int idCompra, Date fecha, int idProveedor) {
        this.idCompra = idCompra;
        this.fecha = fecha;
        this.idProveedor = idProveedor;
    }

    public int getIdCompra() { return idCompra; }
    public void setIdCompra(int idCompra) { this.idCompra = idCompra; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public int getIdProveedor() { return idProveedor; }
    public void setIdProveedor(int idProveedor) { this.idProveedor = idProveedor; }
}
