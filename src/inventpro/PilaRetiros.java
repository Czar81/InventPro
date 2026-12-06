package inventpro;

/**
 * ESQUELETO TEMPORAL para que compile la integracion.
 * Persona 3 reemplaza este archivo con su pila (cima, NodoPila).
 * El GestorInventario solo usa los metodos publicos de abajo.
 */
public class PilaRetiros {

    public PilaRetiros() {
    }

    public boolean vacia() {
        return true; // PENDIENTE Persona 3
    }

    // Pone el retiro en la cima (LIFO)
    public void apilar(Retiro r) {
        // PENDIENTE Persona 3
    }

    // Saca y devuelve el retiro de la cima, o null si esta vacia
    public Retiro desapilar() {
        return null; // PENDIENTE Persona 3
    }

    // Devuelve el retiro de la cima sin sacarlo, o null si esta vacia
    public Retiro verCima() {
        return null; // PENDIENTE Persona 3
    }

    // Devuelve el texto de todos los retiros, empezando por la cima
    public String mostrar() {
        return "(Pila de retiros pendiente - Persona 3)";
    }
}
