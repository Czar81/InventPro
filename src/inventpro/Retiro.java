package inventpro;

/**
 * ESQUELETO TEMPORAL para que compile la integracion.
 * Persona 3 reemplaza este archivo con su version final.
 */
public class Retiro {

    private String codigoProducto;
    private String motivo;
    private int cantidad;
    private String fecha;

    public Retiro() {
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "codigoProducto: " + codigoProducto + " | motivo: " + motivo + " | cantidad: " + cantidad + " | fecha: " + fecha;
    }
}
