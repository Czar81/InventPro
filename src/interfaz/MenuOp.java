package interfaz;

import javax.swing.JOptionPane;
import logica.GestorInventario;
import logica.Validador;
import modelo.Pedido;
import modelo.Producto;
import modelo.Retiro;

/**
 * Menu principal con cuadros de dialogo (JOptionPane).
 * Despues de cada operacion vuelve al inicio del menu hasta elegir l) Salir.
 * Pide y valida los datos con Validador y le pasa el trabajo al GestorInventario.
 * Si el usuario presiona Cancelar en cualquier dato, se cancela la operacion.
 */
public class MenuOp {

    private GestorInventario gestor;
    private Validador validador;
    private int op;

    private static final String TITULO = "InventPro";

    private static final String OPCIONES = "INVENTPRO - Menu principal\n\n"
            + "a) Registrar producto\n"
            + "b) Buscar producto\n"
            + "c) Modificar producto\n"
            + "d) Registrar entrada\n"
            + "e) Registrar salida\n"
            + "f) Ver movimientos\n"
            + "g) Ver arbol de productos\n"
            + "h) Revisar stock minimo\n"
            + "i) Ver pedidos pendientes\n"
            + "j) Retirar producto\n"
            + "k) Ver productos retirados\n"
            + "l) Salir\n\n"
            + "Escriba la letra de la opcion:";

    public MenuOp() {
        gestor = new GestorInventario();
        validador = new Validador();
        op = ' ';
    }

    public void menu() {
        do {
            String texto = JOptionPane.showInputDialog(null, OPCIONES, TITULO,
                    JOptionPane.QUESTION_MESSAGE);
            if (texto == null) {
                // Cancelar o cerrar la ventana del menu se toma como salir
                texto = "l";
            }
            texto = texto.trim().toLowerCase();
            if (!validador.validarOpcion(texto)) {
                error("Opcion incorrecta. Escriba una letra de la a a la l.");
                op = ' ';
            } else {
                op = texto.charAt(0);
                ejecutar();
            }
        } while (op != 'l');
    }

    private void ejecutar() {
        switch (op) {
            case 'a':
                registrarProducto();
                break;
            case 'b':
                buscarProducto();
                break;
            case 'c':
                modificarProducto();
                break;
            case 'd':
                registrarEntrada();
                break;
            case 'e':
                registrarSalida();
                break;
            case 'f':
                verMovimientos();
                break;
            case 'g':
                mostrarTexto("Arbol de productos", gestor.mostrarProductos());
                break;
            case 'h':
                mostrarTexto("Stock minimo", gestor.alertasStockMinimo());
                break;
            case 'i':
                verPedidos();
                break;
            case 'j':
                retirarProducto();
                break;
            case 'k':
                verRetirados();
                break;
            case 'l':
                salir();
                break;
            default:
                error("Opcion incorrecta.");
                break;
        }
    }

    // ---------------------------------------------------------------
    // Opciones
    // ---------------------------------------------------------------

    // a)
    private void registrarProducto() {
        String codigo = pedirCodigo();
        if (codigo == null) {
            return;
        }
        if (gestor.existeProducto(codigo)) {
            error("Ya existe un producto con el codigo " + codigo + ".");
            return;
        }
        Producto p = pedirDatosProducto(codigo, true);
        if (p == null) {
            return;
        }
        // El pedido de reposicion necesita fecha solo si el producto queda en el minimo
        String fecha = "";
        if (p.estaEnStockMinimo()) {
            fecha = pedirFecha();
            if (fecha == null) {
                return;
            }
        }
        if (gestor.registrarProducto(p, fecha)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // b)
    private void buscarProducto() {
        String codigo = pedirCodigo();
        if (codigo == null) {
            return;
        }
        Producto p = gestor.buscarProducto(codigo);
        if (p == null) {
            error("No existe un producto con el codigo " + codigo + ".");
        } else {
            info(p.mostrar());
        }
    }

    // c) Se pueden cambiar nombre, categoria, precio y stock minimo
    private void modificarProducto() {
        String codigo = pedirCodigo();
        if (codigo == null) {
            return;
        }
        Producto actual = gestor.buscarProducto(codigo);
        if (actual == null) {
            error("No existe un producto con el codigo " + codigo + ".");
            return;
        }
        info("Datos actuales:\n" + actual.mostrar()
                + "\n\nLa cantidad no se modifica aqui: use entradas, salidas o retiros.");
        Producto nuevo = pedirDatosProducto(codigo, false);
        if (nuevo == null) {
            return;
        }
        String fecha = "";
        if (!actual.estaEnStockMinimo() && actual.getCantidad() <= nuevo.getStockMinimo()) {
            fecha = pedirFecha();
            if (fecha == null) {
                return;
            }
        }
        if (gestor.modificarProducto(nuevo, fecha)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // d)
    private void registrarEntrada() {
        String codigo = pedirCodigoExistente();
        if (codigo == null) {
            return;
        }
        String cant = pedirCantidadPositiva("Cantidad que entra:");
        if (cant == null) {
            return;
        }
        String fecha = pedirFecha();
        if (fecha == null) {
            return;
        }
        String responsable = pedirTexto("Responsable:");
        if (responsable == null) {
            return;
        }
        if (gestor.registrarEntrada(codigo, Integer.parseInt(cant), fecha, responsable)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // e)
    private void registrarSalida() {
        String codigo = pedirCodigoExistente();
        if (codigo == null) {
            return;
        }
        Producto p = gestor.buscarProducto(codigo);
        String cant = pedirCantidadPositiva("Cantidad que sale (existencia: " + p.getCantidad() + "):");
        if (cant == null) {
            return;
        }
        if (!validador.validarSalida(Integer.parseInt(cant), p.getCantidad())) {
            error("La salida no puede superar la existencia (" + p.getCantidad() + ").");
            return;
        }
        String fecha = pedirFecha();
        if (fecha == null) {
            return;
        }
        String responsable = pedirTexto("Responsable:");
        if (responsable == null) {
            return;
        }
        if (gestor.registrarSalida(codigo, Integer.parseInt(cant), fecha, responsable)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // f) La lista doble se puede ver en los dos sentidos
    private void verMovimientos() {
        String sentido = JOptionPane.showInputDialog(null,
                "Como desea ver los movimientos?\n\n1) Hacia adelante\n2) Hacia atras",
                TITULO, JOptionPane.QUESTION_MESSAGE);
        if (sentido == null) {
            return;
        }
        if (sentido.equals("1")) {
            mostrarTexto("Movimientos (adelante)", gestor.consultarHistorial(true));
        } else if (sentido.equals("2")) {
            mostrarTexto("Movimientos (atras)", gestor.consultarHistorial(false));
        } else {
            error("Opcion incorrecta. Escriba 1 o 2.");
        }
    }

    // i) Muestra la cola y permite atender el pedido del frente
    private void verPedidos() {
        mostrarTexto("Pedidos pendientes", gestor.consultarPedidos());
        if (!gestor.hayPedidos()) {
            return;
        }
        Pedido frente = gestor.verPedidoFrente();
        if (!validador.confirmar("Desea atender el primer pedido?\n" + frente.mostrar())) {
            return;
        }
        String fecha = pedirFecha();
        if (fecha == null) {
            return;
        }
        String responsable = pedirTexto("Responsable que recibe la mercaderia:");
        if (responsable == null) {
            return;
        }
        if (gestor.atenderPedido(fecha, responsable)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // j) Pide confirmacion antes de retirar (RNF-09)
    private void retirarProducto() {
        String codigo = pedirCodigoExistente();
        if (codigo == null) {
            return;
        }
        Producto p = gestor.buscarProducto(codigo);
        String motivo = pedirMotivo();
        if (motivo == null) {
            return;
        }
        String cant = pedirCantidadPositiva("Cantidad a retirar (existencia: " + p.getCantidad() + "):");
        if (cant == null) {
            return;
        }
        if (!validador.validarSalida(Integer.parseInt(cant), p.getCantidad())) {
            error("No se puede retirar mas de la existencia (" + p.getCantidad() + ").");
            return;
        }
        String fecha = pedirFecha();
        if (fecha == null) {
            return;
        }
        if (!validador.confirmar("Se retiraran " + cant + " unidades de " + p.getNombre()
                + " por " + motivo + ".\nEsta operacion no se puede deshacer. Continuar?")) {
            info("Retiro cancelado.");
            return;
        }
        Retiro r = new Retiro();
        r.setCodigoProducto(codigo);
        r.setMotivo(motivo);
        r.setCantidad(Integer.parseInt(cant));
        r.setFecha(fecha);
        if (gestor.retirarProducto(r)) {
            info(gestor.getMensaje());
        } else {
            error(gestor.getMensaje());
        }
    }

    // k) Muestra la pila completa y el retiro de la cima
    private void verRetirados() {
        String texto = gestor.consultarRetiros();
        Retiro cima = gestor.verCimaRetiro();
        if (cima != null) {
            texto += "\nUltimo retiro (cima): " + cima.mostrar();
        }
        mostrarTexto("Productos retirados (ultimo primero)", texto);
    }

    // l)
    private void salir() {
        if (validador.confirmar("Desea salir de InventPro?")) {
            info("Gracias por usar InventPro.");
        } else {
            op = ' '; // vuelve al menu
        }
    }

    // ---------------------------------------------------------------
    // Lectura de datos: repiten la pregunta hasta que el dato sea valido.
    // Devuelven null si el usuario presiona Cancelar.
    // ---------------------------------------------------------------

    private String pedirTexto(String mensaje) {
        while (true) {
            String t = JOptionPane.showInputDialog(null, mensaje, TITULO,
                    JOptionPane.QUESTION_MESSAGE);
            if (t == null) {
                return null;
            }
            if (validador.validarTextoNoVacio(t)) {
                return t.trim();
            }
            error("El campo no puede quedar vacio.");
        }
    }

    private String pedirCodigo() {
        while (true) {
            String c = pedirTexto("Codigo del producto (letras y numeros, ej: P001):");
            if (c == null) {
                return null;
            }
            c = c.toUpperCase();
            if (validador.validarCodigo(c)) {
                return c;
            }
            error("Codigo invalido. Use solo letras y numeros, maximo 10 caracteres.");
        }
    }

    private String pedirCodigoExistente() {
        String codigo = pedirCodigo();
        if (codigo != null && !gestor.existeProducto(codigo)) {
            error("No existe un producto con el codigo " + codigo + ".");
            return null;
        }
        return codigo;
    }

    private String pedirCantidad(String mensaje) {
        while (true) {
            String c = pedirTexto(mensaje);
            if (c == null) {
                return null;
            }
            if (validador.validarCantidad(c)) {
                return c;
            }
            error("Debe ser un numero entero no negativo.");
        }
    }

    private String pedirCantidadPositiva(String mensaje) {
        while (true) {
            String c = pedirCantidad(mensaje);
            if (c == null) {
                return null;
            }
            if (validador.validarCantidadPositiva(c)) {
                return c;
            }
            error("La cantidad debe ser mayor que cero.");
        }
    }

    private String pedirPrecio() {
        while (true) {
            String p = pedirTexto("Precio:");
            if (p == null) {
                return null;
            }
            if (validador.validarPrecio(p)) {
                return p;
            }
            error("Precio invalido. Use un numero no negativo, ej: 1500 o 2.50");
        }
    }

    private String pedirFecha() {
        while (true) {
            String f = pedirTexto("Fecha (dd/mm/aaaa):");
            if (f == null) {
                return null;
            }
            if (validador.validarFecha(f)) {
                return f;
            }
            error("Fecha invalida. Use el formato dd/mm/aaaa, ej: 06/12/2026");
        }
    }

    private String pedirMotivo() {
        while (true) {
            String m = pedirTexto("Motivo del retiro:\n1) Vencido\n2) Danado\n3) Descontinuado");
            if (m == null) {
                return null;
            }
            if (m.equals("1")) {
                return "Vencido";
            } else if (m.equals("2")) {
                return "Danado";
            } else if (m.equals("3")) {
                return "Descontinuado";
            }
            error("Opcion incorrecta. Escriba 1, 2 o 3.");
        }
    }

    // Nombre, categoria, precio, stock minimo y (solo al registrar) cantidad
    private Producto pedirDatosProducto(String codigo, boolean pedirCantidadInicial) {
        String nombre = pedirTexto("Nombre:");
        if (nombre == null) {
            return null;
        }
        String categoria = pedirTexto("Categoria:");
        if (categoria == null) {
            return null;
        }
        String precio = pedirPrecio();
        if (precio == null) {
            return null;
        }
        String cantidad = "0";
        if (pedirCantidadInicial) {
            cantidad = pedirCantidad("Cantidad inicial:");
            if (cantidad == null) {
                return null;
            }
        }
        String minimo = pedirCantidad("Stock minimo:");
        if (minimo == null) {
            return null;
        }
        return new Producto(codigo, nombre, categoria, Double.parseDouble(precio),
                Integer.parseInt(cantidad), Integer.parseInt(minimo));
    }

    // ---------------------------------------------------------------
    // Mensajes
    // ---------------------------------------------------------------

    private void info(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, TITULO, JOptionPane.PLAIN_MESSAGE);
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, TITULO, JOptionPane.WARNING_MESSAGE);
    }

    // Textos largos (recorridos, listas) en un cuadro de mensaje, como Cola.mostrar de Sem06Colas
    private void mostrarTexto(String titulo, String texto) {
        JOptionPane.showMessageDialog(null, texto, titulo, JOptionPane.PLAIN_MESSAGE);
    }
}
