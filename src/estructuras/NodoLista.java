package estructuras;

import modelo.Movimiento;

/**
 * Nodo de la lista doblemente enlazada.
 * Guarda un Movimiento (elemento) y las referencias al nodo anterior y al siguiente.
 */
public class NodoLista {

    private Movimiento elemento;
    private NodoLista anterior;
    private NodoLista siguiente;

    public NodoLista() {
        this.elemento = null;
        this.anterior = null;
        this.siguiente = null;
    }

    public Movimiento getElemento() {
        return elemento;
    }

    public void setElemento(Movimiento elemento) {
        this.elemento = elemento;
    }

    public NodoLista getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoLista anterior) {
        this.anterior = anterior;
    }

    public NodoLista getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLista siguiente) {
        this.siguiente = siguiente;
    }
}
