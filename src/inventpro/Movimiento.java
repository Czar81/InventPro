package inventpro;

/**
 * ESQUELETO TEMPORAL para que compile la integracion.
 * Persona 2 reemplaza este archivo con su version final.
 */
public class Movimiento {

    private String codigoProducto;
    private String tipo;
    private int cantidad;
    private String fecha;
    private String responsable;

    public Movimiento() {
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    @Override
    public String toString() {
        return "codigoProducto: " + codigoProducto + " | tipo: " + tipo + " | cantidad: " + cantidad + " | fecha: " + fecha + " | responsable: " + responsable;
    }
}
