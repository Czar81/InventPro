package estructuras;

import modelo.Producto;

/**
 * Arbol binario de busqueda (BST) con el catalogo de productos.
 * Ordena los productos por codigo: los codigos menores van a la izquierda
 * y los mayores a la derecha (se comparan con compareTo de String).
 * Opciones del menu: a) registrar, b) buscar, c) modificar y g) ver arbol.
 */
public class ArbolBST {

    private NodoArbol raiz;

    public ArbolBST() {
        raiz = null;
    }

    public boolean vacia() {
        return raiz == null;
    }

    public NodoArbol getRaiz() {
        return raiz;
    }

    // a) Registrar producto. No permite codigos duplicados.
    public boolean insertar(Producto p) {
        if (existe(p.getCodigo())) {
            return false;
        }
        raiz = insertarRec(raiz, p);
        return true;
    }

    private NodoArbol insertarRec(NodoArbol actual, Producto p) {
        if (actual == null) {
            return new NodoArbol(p);
        }
        if (p.getCodigo().compareTo(actual.getElemento().getCodigo()) < 0) {
            actual.setIzquierdo(insertarRec(actual.getIzquierdo(), p));
        } else {
            actual.setDerecho(insertarRec(actual.getDerecho(), p));
        }
        return actual;
    }

    // b) Buscar por codigo (recursivo, como buscarRec de Sem11ArbolContactos).
    // Devuelve null si no existe.
    public Producto buscar(String codigo) {
        return buscarRec(raiz, codigo);
    }

    private Producto buscarRec(NodoArbol actual, String codigo) {
        if (actual == null) {
            return null;
        }
        int comparacion = codigo.compareTo(actual.getElemento().getCodigo());
        if (comparacion == 0) {
            return actual.getElemento();
        }
        if (comparacion < 0) {
            return buscarRec(actual.getIzquierdo(), codigo);
        } else {
            return buscarRec(actual.getDerecho(), codigo);
        }
    }

    public boolean existe(String codigo) {
        return buscar(codigo) != null;
    }

    // c) Modificar: copia los datos de p al producto que tiene el mismo codigo.
    // El codigo no cambia, asi el orden del arbol se conserva.
    public boolean modificar(Producto p) {
        Producto actual = buscar(p.getCodigo());
        if (actual == null) {
            return false;
        }
        actual.setNombre(p.getNombre());
        actual.setCategoria(p.getCategoria());
        actual.setPrecio(p.getPrecio());
        actual.setCantidad(p.getCantidad());
        actual.setStockMinimo(p.getStockMinimo());
        return true;
    }

    // g) Recorridos. Devuelven un String para mostrarlo en un JOptionPane.
    public String inorden() {
        return inordenRec(raiz);
    }

    private String inordenRec(NodoArbol actual) {
        if (actual == null) {
            return "";
        }
        return inordenRec(actual.getIzquierdo())
                + actual.getElemento().mostrar() + "\n"
                + inordenRec(actual.getDerecho());
    }

    public String preorden() {
        return preordenRec(raiz);
    }

    private String preordenRec(NodoArbol actual) {
        if (actual == null) {
            return "";
        }
        return actual.getElemento().mostrar() + "\n"
                + preordenRec(actual.getIzquierdo())
                + preordenRec(actual.getDerecho());
    }

    public String postorden() {
        return postordenRec(raiz);
    }

    private String postordenRec(NodoArbol actual) {
        if (actual == null) {
            return "";
        }
        return postordenRec(actual.getIzquierdo())
                + postordenRec(actual.getDerecho())
                + actual.getElemento().mostrar() + "\n";
    }

    // Valor total del inventario: suma de precio * cantidad de cada producto
    public double calcularValorTotal() {
        return calcularRec(raiz);
    }

    private double calcularRec(NodoArbol actual) {
        if (actual == null) {
            return 0;
        }
        return actual.getElemento().calcularValor()
                + calcularRec(actual.getIzquierdo())
                + calcularRec(actual.getDerecho());
    }
}
