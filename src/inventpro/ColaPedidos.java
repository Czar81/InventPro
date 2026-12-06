package inventpro;

/**
 * ESQUELETO TEMPORAL para que compile la integracion.
 * Persona 3 reemplaza este archivo con su cola (inicio, fin, NodoCola).
 * El GestorInventario solo usa los metodos publicos de abajo.
 */
public class ColaPedidos {

    public ColaPedidos() {
    }

    public boolean vacia() {
        return true; // PENDIENTE Persona 3
    }

    // Agrega el pedido al final (FIFO)
    public void encolar(Pedido p) {
        // PENDIENTE Persona 3
    }

    // Saca y devuelve el pedido del frente, o null si esta vacia
    public Pedido desencolar() {
        return null; // PENDIENTE Persona 3
    }

    // Devuelve el pedido del frente sin sacarlo, o null si esta vacia
    public Pedido verFrente() {
        return null; // PENDIENTE Persona 3
    }

    // Devuelve el texto de todos los pedidos, del frente al final
    public String mostrar() {
        return "(Cola de pedidos pendiente - Persona 3)";
    }
}
