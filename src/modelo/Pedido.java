package modelo;

/**
 * Pedido de reposicion cuando un producto llega al stock minimo.
 * Va dentro de cada NodoCola de la ColaPedidos.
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

    // Datos del pedido en una linea, para el JOptionPane
    public String mostrar() {
        return "Pedido | Producto: " + codigoProducto + " | Cantidad: " + cantidad + " | Fecha: " + fecha;
    }
}
