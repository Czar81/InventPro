package modelo;

/**
 * Un producto del inventario.
 * Cada NodoArbol del ArbolBST guarda uno y el arbol los ordena por codigo.
 */
public class Producto {

    private String codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidad;
    private int stockMinimo;

    public Producto() {
        this.codigo = "";
        this.nombre = "";
        this.categoria = "";
        this.precio = 0;
        this.cantidad = 0;
        this.stockMinimo = 0;
    }

    public Producto(String codigo, String nombre, String categoria,
                    double precio, int cantidad, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    // Valor del producto en inventario: precio por cantidad
    public double calcularValor() {
        return precio * cantidad;
    }

    // True si la existencia llego al stock minimo o esta por debajo
    public boolean estaEnStockMinimo() {
        return cantidad <= stockMinimo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    // Datos del producto en una linea, para el JOptionPane
    public String mostrar() {
        return "Codigo: " + codigo + " | Nombre: " + nombre
                + " | Categoria: " + categoria + " | Precio: " + precio
                + " | Cantidad: " + cantidad + " | Stock min: " + stockMinimo
                + " | Valor: " + calcularValor();
    }
}
