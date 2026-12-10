package modelo;

/**
 * Clase de datos: una entrada o salida de inventario.
 * Se guarda dentro de cada NodoLista de la ListaDoble.
 */
public class Movimiento {

    private String codigoMovimiento;
    private String codigoProducto;
    private String nombreProducto;
    private String tipo;
    private int cantidad;
    private String fecha;
    private String responsable;

    public Movimiento() {
        this.codigoMovimiento = "";
        this.codigoProducto = "";
        this.nombreProducto = "";
        this.tipo = "";
        this.cantidad = 0;
        this.fecha = "";
        this.responsable = "";
    }

    public String getCodigoMovimiento() {
        return codigoMovimiento;
    }

    public void setCodigoMovimiento(String codigoMovimiento) {
        this.codigoMovimiento = codigoMovimiento;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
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

    // Texto con los datos, para mostrarlos en los cuadros de dialogo
    public String mostrar() {
        return "Mov: " + codigoMovimiento + " | " + tipo + " | Producto: " + codigoProducto
                + " - " + nombreProducto + " | Cantidad: " + cantidad
                + " | Fecha: " + fecha + " | Responsable: " + responsable;
    }
}
