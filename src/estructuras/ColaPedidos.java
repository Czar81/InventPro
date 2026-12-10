package estructuras;

import modelo.Pedido;

/**
 * Cola (FIFO) de pedidos de reposicion por stock minimo.
 * El primer pedido que entra es el primero en atenderse.
 * Opcion del menu: i) ver pedidos pendientes y atender el primero.
 */
public class ColaPedidos {

    private NodoCola inicio;
    private NodoCola fin;

    public ColaPedidos() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean vacia() {
        return inicio == null;
    }

    // Agrega el pedido al final (FIFO)
    public void encolar(Pedido p) {
        NodoCola nuevo = new NodoCola();
        nuevo.setElemento(p);
        if (vacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }

    // Saca y devuelve el pedido del frente, o null si esta vacia
    public Pedido desencolar() {
        if (vacia()) {
            return null;
        }
        Pedido p = inicio.getElemento();
        inicio = inicio.getSiguiente();
        if (inicio == null) {
            fin = null;
        }
        return p;
    }

    // Devuelve el pedido del frente sin sacarlo, o null si esta vacia
    public Pedido verFrente() {
        if (vacia()) {
            return null;
        }
        return inicio.getElemento();
    }

    // Devuelve el texto de todos los pedidos, del frente al final
    public String mostrar() {
        if (vacia()) {
            return "Cola vacia";
        }
        String s = "";
        NodoCola aux = inicio;
        while (aux != null) {
            s += aux.getElemento().mostrar() + "\n";
            aux = aux.getSiguiente();
        }
        return s;
    }
}
