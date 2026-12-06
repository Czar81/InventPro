package estructuras;

import modelo.Pedido;

/**
 * Nodo de la cola de pedidos: un Pedido (elemento) y el nodo siguiente.
 */
public class NodoCola {

    private Pedido elemento;
    private NodoCola siguiente;

    public NodoCola() {
        this.elemento = null;
        this.siguiente = null;
    }

    public Pedido getElemento() {
        return elemento;
    }

    public void setElemento(Pedido elemento) {
        this.elemento = elemento;
    }

    public NodoCola getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCola siguiente) {
        this.siguiente = siguiente;
    }
}
