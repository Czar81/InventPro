package logica;

import estructuras.ArbolBST;
import estructuras.ColaPedidos;
import estructuras.ListaDoble;
import estructuras.NodoArbol;
import estructuras.PilaRetiros;
import modelo.Movimiento;
import modelo.Pedido;
import modelo.Producto;
import modelo.Retiro;

/**
 * Clase gestora: conecta las cuatro estructuras del sistema.
 *
 *  - arbol     (ArbolBST)    catalogo de productos por codigo
 *  - historial (ListaDoble)  entradas y salidas
 *  - pedidos   (ColaPedidos) pedidos de reposicion por stock minimo (FIFO)
 *  - retiros   (PilaRetiros) productos vencidos, danados o descontinuados (LIFO)
 *
 * Ejemplo del flujo integrado: una salida que deja un producto en el stock
 * minimo actualiza la cantidad en el arbol, queda registrada en la lista
 * y genera un pedido en la cola.
 *
 * Esta clase no muestra ventanas: devuelve true/false o texto, y deja en
 * "mensaje" el detalle de la ultima operacion para que MenuOp lo muestre.
 */
public class GestorInventario {

    private ArbolBST arbol;
    private ListaDoble historial;
    private ColaPedidos pedidos;
    private PilaRetiros retiros;
    private Validador validador;
    private String mensaje;
    private int contadorMovimientos;

    public GestorInventario() {
        arbol = new ArbolBST();
        historial = new ListaDoble();
        pedidos = new ColaPedidos();
        retiros = new PilaRetiros();
        validador = new Validador();
        mensaje = "";
        contadorMovimientos = 0;
    }

    // Detalle de la ultima operacion (errores o alertas)
    public String getMensaje() {
        return mensaje;
    }

    // ---------------------------------------------------------------
    // Productos (ArbolBST) - opciones a, b, c y g
    // ---------------------------------------------------------------

    // a) Registra el producto si el codigo no esta repetido.
    // Si queda en el stock minimo genera el pedido (fecha para el pedido).
    public boolean registrarProducto(Producto p, String fecha) {
        if (arbol.existe(p.getCodigo())) {
            mensaje = "Ya existe un producto con el codigo " + p.getCodigo() + ".";
            return false;
        }
        arbol.insertar(p);
        mensaje = "Producto registrado.";
        verificarStockMinimo(p, true, fecha);
        return true;
    }

    // b) Busca por codigo, devuelve null si no existe
    public Producto buscarProducto(String codigo) {
        return arbol.buscar(codigo);
    }

    public boolean existeProducto(String codigo) {
        return arbol.existe(codigo);
    }

    // c) Modifica nombre, categoria, precio y stock minimo.
    // La cantidad solo cambia con entradas, salidas, pedidos y retiros,
    // asi todo cambio de existencias queda registrado en el historial.
    // Si el nuevo stock minimo deja el producto en el minimo, genera el pedido.
    public boolean modificarProducto(Producto p, String fecha) {
        Producto actual = arbol.buscar(p.getCodigo());
        if (actual == null) {
            mensaje = "No existe un producto con el codigo " + p.getCodigo() + ".";
            return false;
        }
        p.setCantidad(actual.getCantidad());
        boolean estabaSobreMinimo = !actual.estaEnStockMinimo();
        arbol.modificar(p);
        mensaje = "Producto modificado.";
        verificarStockMinimo(actual, estabaSobreMinimo, fecha);
        return true;
    }

    // g) Los tres recorridos del arbol y el valor total
    public String mostrarProductos() {
        if (arbol.vacia()) {
            return "No hay productos registrados.";
        }
        return "INORDEN (ordenado por codigo)\n" + arbol.inorden()
                + "\nPREORDEN\n" + arbol.preorden()
                + "\nPOSTORDEN\n" + arbol.postorden()
                + "\nValor total del inventario: " + calcularValorTotal();
    }

    public double calcularValorTotal() {
        return arbol.calcularValorTotal();
    }

    // ---------------------------------------------------------------
    // Movimientos (ListaDoble) - opciones d, e y f
    // ---------------------------------------------------------------

    // d) Suma la cantidad al producto y guarda el movimiento
    public boolean registrarEntrada(String codigo, int cant, String fecha, String responsable) {
        Producto p = arbol.buscar(codigo);
        if (p == null) {
            mensaje = "No existe un producto con el codigo " + codigo + ".";
            return false;
        }
        if (cant <= 0) {
            mensaje = "La cantidad debe ser mayor que cero.";
            return false;
        }
        p.setCantidad(p.getCantidad() + cant);
        guardarMovimiento(p, "ENTRADA", cant, fecha, responsable);
        mensaje = "Entrada registrada. Nueva existencia: " + p.getCantidad();
        return true;
    }

    // e) Resta la cantidad si alcanza la existencia, guarda el movimiento
    // y revisa el stock minimo (puede generar un pedido en la cola)
    public boolean registrarSalida(String codigo, int cant, String fecha, String responsable) {
        Producto p = arbol.buscar(codigo);
        if (p == null) {
            mensaje = "No existe un producto con el codigo " + codigo + ".";
            return false;
        }
        if (!validador.validarSalida(cant, p.getCantidad())) {
            mensaje = "La salida no puede superar la existencia (" + p.getCantidad()
                    + ") y debe ser mayor que cero.";
            return false;
        }
        boolean estabaSobreMinimo = !p.estaEnStockMinimo();
        p.setCantidad(p.getCantidad() - cant);
        guardarMovimiento(p, "SALIDA", cant, fecha, responsable);
        mensaje = "Salida registrada. Nueva existencia: " + p.getCantidad();
        verificarStockMinimo(p, estabaSobreMinimo, fecha);
        return true;
    }

    // f) Historial hacia adelante (true) o hacia atras (false)
    public String consultarHistorial(boolean adelante) {
        if (historial.vacia()) {
            return "No hay movimientos registrados.";
        }
        if (adelante) {
            return historial.mostrarAdelante();
        }
        return historial.mostrarAtras();
    }

    // Cada movimiento recibe un codigo consecutivo (M1, M2, ...)
    private void guardarMovimiento(Producto p, String tipo, int cant,
                                   String fecha, String responsable) {
        contadorMovimientos++;
        Movimiento m = new Movimiento();
        m.setCodigoMovimiento("M" + contadorMovimientos);
        m.setCodigoProducto(p.getCodigo());
        m.setNombreProducto(p.getNombre());
        m.setTipo(tipo);
        m.setCantidad(cant);
        m.setFecha(fecha);
        m.setResponsable(responsable);
        historial.insertar(m);
    }

    // ---------------------------------------------------------------
    // Stock minimo y pedidos (ColaPedidos) - opciones h e i
    // ---------------------------------------------------------------

    // Si el producto esta en stock minimo agrega la alerta al mensaje.
    // Solo genera el pedido cuando el producto acaba de llegar al minimo
    // (antes estaba por encima), para no encolar pedidos repetidos.
    public void verificarStockMinimo(Producto p, boolean estabaSobreMinimo, String fecha) {
        if (!p.estaEnStockMinimo()) {
            return;
        }
        mensaje += "\nALERTA: " + p.getNombre() + " (" + p.getCodigo()
                + ") esta en stock minimo (" + p.getCantidad()
                + " de minimo " + p.getStockMinimo() + ").";
        if (estabaSobreMinimo) {
            int cantPedido = calcularCantidadPedido(p);
            generarPedido(p.getCodigo(), cantPedido, fecha);
            mensaje += "\nSe genero un pedido de reposicion por " + cantPedido + " unidades.";
        }
    }

    // Se pide lo necesario para llegar al doble del stock minimo (minimo 1)
    private int calcularCantidadPedido(Producto p) {
        int cant = p.getStockMinimo() * 2 - p.getCantidad();
        if (cant < 1) {
            cant = 1;
        }
        return cant;
    }

    public void generarPedido(String codigo, int cant, String fecha) {
        Pedido pedido = new Pedido();
        pedido.setCodigoProducto(codigo);
        pedido.setCantidad(cant);
        pedido.setFecha(fecha);
        pedidos.encolar(pedido);
    }

    // h) Recorre el arbol y lista los productos en stock minimo
    public String alertasStockMinimo() {
        String texto = alertasRec(arbol.getRaiz());
        if (texto.length() == 0) {
            return "Ningun producto esta en stock minimo.";
        }
        return "Productos en stock minimo:\n" + texto;
    }

    private String alertasRec(NodoArbol nodo) {
        if (nodo == null) {
            return "";
        }
        String texto = alertasRec(nodo.getIzquierdo());
        Producto p = nodo.getElemento();
        if (p.estaEnStockMinimo()) {
            texto += p.getCodigo() + " - " + p.getNombre() + ": " + p.getCantidad()
                    + " (minimo " + p.getStockMinimo() + ")\n";
        }
        return texto + alertasRec(nodo.getDerecho());
    }

    public boolean hayPedidos() {
        return !pedidos.vacia();
    }

    public Pedido verPedidoFrente() {
        return pedidos.verFrente();
    }

    // i) Lista de pedidos pendientes
    public String consultarPedidos() {
        if (pedidos.vacia()) {
            return "No hay pedidos pendientes.";
        }
        return pedidos.mostrar();
    }

    // i) Atiende el pedido del frente: lo saca de la cola, suma la mercaderia
    // al producto en el arbol y lo registra como ENTRADA en la lista
    public boolean atenderPedido(String fecha, String responsable) {
        if (pedidos.vacia()) {
            mensaje = "No hay pedidos pendientes.";
            return false;
        }
        Pedido pedido = pedidos.desencolar();
        Producto p = arbol.buscar(pedido.getCodigoProducto());
        if (p == null) {
            mensaje = "El producto del pedido ya no existe. Se descarto el pedido.";
            return false;
        }
        p.setCantidad(p.getCantidad() + pedido.getCantidad());
        guardarMovimiento(p, "ENTRADA", pedido.getCantidad(), fecha, responsable);
        mensaje = "Pedido atendido: +" + pedido.getCantidad() + " de " + p.getNombre()
                + ". Nueva existencia: " + p.getCantidad();
        return true;
    }

    // ---------------------------------------------------------------
    // Retiros (PilaRetiros) - opciones j y k
    // ---------------------------------------------------------------

    // j) Descuenta la cantidad retirada y guarda el retiro en la pila.
    // La confirmacion (RNF-09) se pide en MenuOp antes de llamar aqui.
    public boolean retirarProducto(Retiro r) {
        Producto p = arbol.buscar(r.getCodigoProducto());
        if (p == null) {
            mensaje = "No existe un producto con el codigo " + r.getCodigoProducto() + ".";
            return false;
        }
        if (!validador.validarSalida(r.getCantidad(), p.getCantidad())) {
            mensaje = "No se puede retirar mas de la existencia (" + p.getCantidad() + ").";
            return false;
        }
        boolean estabaSobreMinimo = !p.estaEnStockMinimo();
        p.setCantidad(p.getCantidad() - r.getCantidad());
        retiros.apilar(r);
        mensaje = "Retiro registrado. Nueva existencia: " + p.getCantidad();
        verificarStockMinimo(p, estabaSobreMinimo, r.getFecha());
        return true;
    }

    // k) Retiro de la cima (el ultimo registrado) sin sacarlo de la pila
    public Retiro verCimaRetiro() {
        return retiros.verCima();
    }

    // k) Retiros desde el ultimo registrado (cima de la pila)
    public String consultarRetiros() {
        if (retiros.vacia()) {
            return "No hay productos retirados.";
        }
        return retiros.mostrar();
    }
}
