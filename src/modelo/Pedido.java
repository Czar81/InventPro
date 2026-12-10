package modelo;

/**
 * Clase de datos: un pedido de reposicion por stock minimo.
 * Se guarda dentro de cada NodoCola de la ColaPedidos.
 */
public class Pedido {

    private String codigoProducto;
    private int cantidad;
    private String fecha;

    public Pedido() {
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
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
        return "Pedido | Producto: " + codigoProducto + " | Cantidad: " + cantidad + " | Fecha: " + fecha;
    }
}
