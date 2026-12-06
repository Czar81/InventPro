package inventpro;

public class ArbolBST {
    public NodoArbol raiz;

    public ArbolBST() {
        raiz = null;
    }

    // a) Registrar producto - no permite codigos duplicados
    public boolean insertar(Producto nuevo) {
        if (buscar(nuevo.codigo) != null) {
            return false; // ya existe
        }
        raiz = insertarRec(raiz, nuevo);
        return true;
    }

    private NodoArbol insertarRec(NodoArbol actual, Producto nuevo) {
        if (actual == null) {
            return new NodoArbol(nuevo);
        }
        if (nuevo.codigo < actual.producto.codigo) {
            actual.izquierdo = insertarRec(actual.izquierdo, nuevo);
        } else {
            actual.derecho = insertarRec(actual.derecho, nuevo);
        }
        return actual;
    }

    // b) Buscar por codigo
    public Producto buscar(int codigo) {
        NodoArbol actual = raiz;
        while (actual != null) {
            if (codigo == actual.producto.codigo) {
                return actual.producto;
            }
            if (codigo < actual.producto.codigo) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }
        return null;
    }

    // c) Modificar nombre, precio o cantidad
    public boolean modificar(int codigo, String nuevoNombre, double nuevoPrecio, int nuevaCantidad) {
        Producto p = buscar(codigo);
        if (p == null) {
            return false;
        }
        p.nombre = nuevoNombre;
        p.precio = nuevoPrecio;
        p.cantidad = nuevaCantidad;
        return true;
    }

    // g) Recorridos
    public void inorden() {
        inordenRec(raiz);
    }

    private void inordenRec(NodoArbol actual) {
        if (actual != null) {
            inordenRec(actual.izquierdo);
            System.out.println(actual.producto);
            inordenRec(actual.derecho);
        }
    }

    public void preorden() {
        preordenRec(raiz);
    }

    private void preordenRec(NodoArbol actual) {
        if (actual != null) {
            System.out.println(actual.producto);
            preordenRec(actual.izquierdo);
            preordenRec(actual.derecho);
        }
    }

    public void postorden() {
        postordenRec(raiz);
    }

    private void postordenRec(NodoArbol actual) {
        if (actual != null) {
            postordenRec(actual.izquierdo);
            postordenRec(actual.derecho);
            System.out.println(actual.producto);
        }
    }

    // Calcular valor total de todo el inventario
    public double calcularValorTotal() {
        return calcularRec(raiz);
    }

    private double calcularRec(NodoArbol actual) {
        if (actual == null) {
            return 0;
        }
        return actual.producto.valorTotal()
             + calcularRec(actual.izquierdo)
             + calcularRec(actual.derecho);
    }
}
