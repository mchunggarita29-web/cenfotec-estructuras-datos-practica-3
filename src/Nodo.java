/**
 * Representa un elemento almacenado dentro del montículo.
 * Cada nodo tiene una llave numérica, que determina su prioridad
 * (menor llave = mayor prioridad), y un dato asociado.
 */
public class Nodo {

    // Atributos
    private final int llave;
    private final String dato;

    // Métodos
    // Constructor
    public Nodo(int llave, String dato) {
        this.llave = llave;
        this.dato = dato;
    }

    // Getters
    public int getLlave() {
        return llave;
    }

    public String getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return dato.isEmpty() ? String.valueOf(llave) : llave + "(" + dato + ")";
    }
}
