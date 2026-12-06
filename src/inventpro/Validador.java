package inventpro;

import javax.swing.JOptionPane;

/**
 * Validaciones de los datos que escribe el usuario.
 * Revisa caracter por caracter con charAt (sin arreglos ni split).
 */
public class Validador {

    // Codigo: no vacio, maximo 10 caracteres, solo letras y numeros (ej: P001)
    public boolean validarCodigo(String codigo) {
        if (!validarTextoNoVacio(codigo) || codigo.trim().length() > 10) {
            return false;
        }
        String c = codigo.trim();
        for (int i = 0; i < c.length(); i++) {
            if (!Character.isLetterOrDigit(c.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Cantidad: entero no negativo (solo digitos, maximo 9 para no desbordar int)
    public boolean validarCantidad(String texto) {
        if (!validarTextoNoVacio(texto)) {
            return false;
        }
        String t = texto.trim();
        if (t.length() > 9) {
            return false;
        }
        for (int i = 0; i < t.length(); i++) {
            if (!Character.isDigit(t.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Cantidad mayor que cero (para entradas, salidas y retiros)
    public boolean validarCantidadPositiva(String texto) {
        return validarCantidad(texto) && Integer.parseInt(texto.trim()) > 0;
    }

    // Precio: numero no negativo con un punto decimal opcional (ej: 1500 o 2.50)
    public boolean validarPrecio(String texto) {
        if (!validarTextoNoVacio(texto)) {
            return false;
        }
        String t = texto.trim();
        int puntos = 0;
        int digitos = 0;
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (ch == '.') {
                puntos++;
            } else if (Character.isDigit(ch)) {
                digitos++;
            } else {
                return false;
            }
        }
        return puntos <= 1 && digitos > 0 && digitos <= 12;
    }

    // Una salida no puede superar la existencia: c = cantidad, s = stock actual
    public boolean validarSalida(int c, int s) {
        return c > 0 && c <= s;
    }

    public boolean validarTextoNoVacio(String t) {
        return t != null && t.trim().length() > 0;
    }

    // Fecha como String con formato dd/mm/aaaa (ej: 06/12/2026)
    public boolean validarFecha(String fecha) {
        if (fecha == null) {
            return false;
        }
        String f = fecha.trim();
        if (f.length() != 10 || f.charAt(2) != '/' || f.charAt(5) != '/') {
            return false;
        }
        for (int i = 0; i < f.length(); i++) {
            if (i != 2 && i != 5 && !Character.isDigit(f.charAt(i))) {
                return false;
            }
        }
        int dia = Integer.parseInt(f.substring(0, 2));
        int mes = Integer.parseInt(f.substring(3, 5));
        return dia >= 1 && dia <= 31 && mes >= 1 && mes <= 12;
    }

    // Opcion del menu: una sola letra entre a y l
    public boolean validarOpcion(String texto) {
        if (!validarTextoNoVacio(texto) || texto.trim().length() != 1) {
            return false;
        }
        char letra = Character.toLowerCase(texto.trim().charAt(0));
        return letra >= 'a' && letra <= 'l';
    }

    // Pide confirmacion antes de una operacion definitiva (RNF-09)
    public boolean confirmar(String mensaje) {
        int respuesta = JOptionPane.showConfirmDialog(null, mensaje,
                "Confirmar", JOptionPane.YES_NO_OPTION);
        return respuesta == JOptionPane.YES_OPTION;
    }
}
