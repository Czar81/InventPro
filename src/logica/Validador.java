package logica;

import javax.swing.JOptionPane;

/**
 * Validaciones de los datos que escribe el usuario.
 * Revisa caracter por caracter con charAt (visto en clase, recursividad),
 * sin Character, substring ni split. MenuOp limpia el texto (trim y
 * mayusculas/minusculas) antes de validar.
 */
public class Validador {

    // Digito: caracter entre '0' y '9'
    private boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    // Codigo (ya en mayusculas): no vacio, maximo 10 caracteres, solo letras y numeros (ej: P001)
    public boolean validarCodigo(String codigo) {
        if (codigo == null || codigo.length() == 0 || codigo.length() > 10) {
            return false;
        }
        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);
            if (!esDigito(c) && !(c >= 'A' && c <= 'Z')) {
                return false;
            }
        }
        return true;
    }

    // Cantidad: entero no negativo (solo digitos, maximo 9 para no desbordar int)
    public boolean validarCantidad(String texto) {
        if (texto == null || texto.length() == 0 || texto.length() > 9) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!esDigito(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Cantidad mayor que cero (para entradas, salidas y retiros)
    public boolean validarCantidadPositiva(String texto) {
        return validarCantidad(texto) && Integer.parseInt(texto) > 0;
    }

    // Precio: numero no negativo con un punto decimal opcional (ej: 1500 o 2.50)
    public boolean validarPrecio(String texto) {
        if (texto == null || texto.length() == 0) {
            return false;
        }
        int puntos = 0;
        int digitos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char ch = texto.charAt(i);
            if (ch == '.') {
                puntos++;
            } else if (esDigito(ch)) {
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

    // Texto con al menos un caracter distinto de espacio
    public boolean validarTextoNoVacio(String t) {
        if (t == null) {
            return false;
        }
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) != ' ') {
                return true;
            }
        }
        return false;
    }

    // Fecha como String con formato dd/mm/aaaa (ej: 06/12/2026)
    public boolean validarFecha(String f) {
        if (f == null || f.length() != 10 || f.charAt(2) != '/' || f.charAt(5) != '/') {
            return false;
        }
        for (int i = 0; i < f.length(); i++) {
            if (i != 2 && i != 5 && !esDigito(f.charAt(i))) {
                return false;
            }
        }
        int dia = (f.charAt(0) - '0') * 10 + (f.charAt(1) - '0');
        int mes = (f.charAt(3) - '0') * 10 + (f.charAt(4) - '0');
        return dia >= 1 && dia <= 31 && mes >= 1 && mes <= 12;
    }

    // Opcion del menu: una sola letra minuscula entre a y l
    public boolean validarOpcion(String texto) {
        if (texto == null || texto.length() != 1) {
            return false;
        }
        char letra = texto.charAt(0);
        return letra >= 'a' && letra <= 'l';
    }

    // Pide confirmacion antes de una operacion definitiva (RNF-09).
    // Escribe S (si) o N (no). Cancelar cuenta como no.
    public boolean confirmar(String mensaje) {
        while (true) {
            String r = JOptionPane.showInputDialog(null,
                    mensaje + "\n\nEscriba S para si o N para no:", "Confirmar",
                    JOptionPane.QUESTION_MESSAGE);
            if (r == null || r.equals("N")) {
                return false;
            }
            if (r.equals("S")) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "Escriba S o N (en mayuscula).",
                    "Confirmar", JOptionPane.WARNING_MESSAGE);
        }
    }
}
