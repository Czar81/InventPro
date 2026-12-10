package estructuras;

import modelo.Movimiento;

/**
 * Lista doblemente enlazada con el historial de movimientos (entradas y salidas).
 * Cada movimiento se agrega al final, asi la lista queda en orden cronologico
 * y se puede recorrer hacia adelante (inicio a fin) y hacia atras (fin a inicio).
 * Opciones del menu: d) entrada, e) salida y f) ver movimientos.
 */
public class ListaDoble {

    private NodoLista inicio;
    private NodoLista fin;

    public ListaDoble() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean vacia() {
        return inicio == null;
    }

    // Agrega el movimiento al final de la lista
    public void insertar(Movimiento m) {
        NodoLista nuevo = new NodoLista();
        nuevo.setElemento(m);
        if (vacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            nuevo.setAnterior(fin);
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }

    // Recorre de inicio a fin y devuelve el texto para el JOptionPane
    public String mostrarAdelante() {
        if (vacia()) {
            return "Lista vacia";
        }
        String s = "";
        NodoLista aux = inicio;
        while (aux != null) {
            s += aux.getElemento().mostrar() + "\n";
            aux = aux.getSiguiente();
        }
        return s;
    }

    // Recorre de fin a inicio y devuelve el texto para el JOptionPane
    public String mostrarAtras() {
        if (vacia()) {
            return "Lista vacia";
        }
        String s = "";
        NodoLista aux = fin;
        while (aux != null) {
            s += aux.getElemento().mostrar() + "\n";
            aux = aux.getAnterior();
        }
        return s;
    }
}
