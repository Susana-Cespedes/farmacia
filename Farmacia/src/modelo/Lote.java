
package modelo;

import java.util.Date;

public class Lote {
    private int idLote;
    private int idMedicamento;
    private Date fechaCaducidad;
    private int cantidad;

    public Lote() {}

    public Lote(int idLote, int idMedicamento, Date fechaCaducidad, int cantidad) {
        this.idLote = idLote;
        this.idMedicamento = idMedicamento;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = cantidad;
    }

    public int getIdLote() { return idLote; }
    public void setIdLote(int idLote) { this.idLote = idLote; }

    public int getIdMedicamento() { return idMedicamento; }
    public void setIdMedicamento(int idMedicamento) { this.idMedicamento = idMedicamento; }

    public Date getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(Date fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
