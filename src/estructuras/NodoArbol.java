package estructuras;

import modelo.Producto;

/**
 * Nodo del arbol binario de busqueda.
 * Guarda un Producto (elemento) y las referencias a sus dos hijos.
 */
public class NodoArbol {

    private Producto elemento;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol() {
        this.elemento = null;
        this.izquierdo = null;
        this.derecho = null;
    }

    public NodoArbol(Producto elemento) {
        this.elemento = elemento;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Producto getElemento() {
        return elemento;
    }

    public void setElemento(Producto elemento) {
        this.elemento = elemento;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }
}
