package estructuras;

import modelo.Retiro;

/**
 * Nodo de la pila de retiros: un Retiro (elemento) y el nodo siguiente (el de abajo).
 */
public class NodoPila {

    private Retiro elemento;
    private NodoPila siguiente;

    public NodoPila() {
        this.elemento = null;
        this.siguiente = null;
    }

    public Retiro getElemento() {
        return elemento;
    }

    public void setElemento(Retiro elemento) {
        this.elemento = elemento;
    }

    public NodoPila getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPila siguiente) {
        this.siguiente = siguiente;
    }
}
