package modelo;

/**
 * Clase de datos: un producto retirado (vencido, danado o descontinuado).
 * Se guarda dentro de cada NodoPila de la PilaRetiros.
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

    // Texto con los datos, para mostrarlos en los cuadros de dialogo
    public String mostrar() {
        return "Retiro | Producto: " + codigoProducto + " | Motivo: " + motivo + " | Cantidad: " + cantidad + " | Fecha: " + fecha;
    }
}
