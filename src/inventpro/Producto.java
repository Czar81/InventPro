package inventpro;

public class Producto {
    public int codigo;
    public String nombre;
    public double precio;
    public int cantidad;

    public Producto(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double valorTotal() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo + " | Nombre: " + nombre +
               " | Precio: " + precio + " | Cantidad: " + cantidad +
               " | Valor total: " + valorTotal();
    }
}
