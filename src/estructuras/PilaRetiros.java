package estructuras;

import modelo.Retiro;

/**
 * Pila (LIFO) de productos retirados (vencidos, danados o descontinuados).
 * El ultimo retiro registrado queda en la cima.
 * Opciones del menu: j) retirar producto y k) ver productos retirados.
 */
public class PilaRetiros {

    private NodoPila cima;

    public PilaRetiros() {
        this.cima = null;
    }

    public boolean vacia() {
        return cima == null;
    }

    // Pone el retiro en la cima (LIFO)
    public void apilar(Retiro r) {
        NodoPila nuevo = new NodoPila();
        nuevo.setElemento(r);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    // Saca y devuelve el retiro de la cima, o null si esta vacia
    public Retiro desapilar() {
        if (vacia()) {
            return null;
        }
        Retiro r = cima.getElemento();
        cima = cima.getSiguiente();
        return r;
    }

    // Devuelve el retiro de la cima sin sacarlo, o null si esta vacia
    public Retiro verCima() {
        if (vacia()) {
            return null;
        }
        return cima.getElemento();
    }

    // Devuelve el texto de todos los retiros, empezando por la cima
    public String mostrar() {
        if (vacia()) {
            return "Pila vacia";
        }
        String s = "";
        NodoPila aux = cima;
        while (aux != null) {
            s += aux.getElemento().mostrar() + "\n";
            aux = aux.getSiguiente();
        }
        return s;
    }
}
