import java.util.ArrayList;
import java.util.List;

/**
 * Montículo mínimo (min-heap) implementado sobre un ArrayList.
 * <p>
 * La casilla 0 corresponde a la cima (el nodo con la llave más pequeña).
 * Para un nodo en el índice i: su hijo izquierdo está en 2i + 1, su hijo
 * derecho en 2i + 2 y su padre en (i - 1) / 2. Se permiten llaves duplicadas.
 */
public class MinHeap {

    // Atributos
    private ArrayList<Nodo> monticulo;

    // Métodos
    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Fórmulas de navegación dentro del arreglo
    private int padre(int i) {
        return (i - 1) / 2;
    }

    private int hijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int hijoDerecho(int i) {
        return 2 * i + 2;
    }

    /**
     * Inserta un nuevo nodo al final del arreglo y lo sube hasta su
     * posición correcta mediante upHeapify().
     *
     * @param llave prioridad del nuevo nodo
     * @param dato  información asociada al nodo
     */
    public void insertar(int llave, String dato) {
        monticulo.add(new Nodo(llave, dato));
        upHeapify(monticulo.size() - 1);
    }

    /**
     * Retorna y elimina la cima del montículo. El último elemento del
     * arreglo pasa a la cima y se baja con downHeapify() para restaurar
     * la propiedad de ordenamiento.
     *
     * @return el nodo con la llave mínima, o null si el montículo está vacío
     */
    public Nodo eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        Nodo minimo = monticulo.getFirst();
        Nodo ultimo = monticulo.removeLast();
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return minimo;
    }

    /**
     * Consulta la cima del montículo sin eliminarla.
     *
     * @return el nodo con la llave mínima, o null si el montículo está vacío
     */
    public Nodo peek() {
        return estaVacio() ? null : monticulo.getFirst();
    }

    /**
     * Convierte un arreglo potencialmente desordenado en un montículo válido
     * y reemplaza el contenido anterior del atributo monticulo.
     * Se aplica downHeapify() desde el último nodo interno hasta la cima
     * (construcción de abajo hacia arriba, de costo O(n)).
     *
     * @param arreglo nodos en cualquier orden
     */
    public void heapify(List<Nodo> arreglo) {
        monticulo = new ArrayList<>(arreglo);
        for (int i = padre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    /**
     * Sube recursivamente el nodo del índice i, intercambiándolo con su
     * padre mientras su llave sea menor que la de él.
     */
    private void upHeapify(int i) {
        if (i > 0 && monticulo.get(i).getLlave() < monticulo.get(padre(i)).getLlave()) {
            intercambiar(i, padre(i));
            upHeapify(padre(i)); // El nodo quedó en la posición del padre: se revisa de nuevo
        }
    }

    /**
     * Baja recursivamente el nodo del índice i, intercambiándolo con su
     * hijo más pequeño mientras alguno de sus hijos tenga una llave menor.
     */
    private void downHeapify(int i) {
        int menor = i;
        int izquierdo = hijoIzquierdo(i);
        int derecho = hijoDerecho(i);

        if (izquierdo < monticulo.size() && monticulo.get(izquierdo).getLlave() < monticulo.get(menor).getLlave()) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size() && monticulo.get(derecho).getLlave() < monticulo.get(menor).getLlave()) {
            menor = derecho;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor); // El nodo bajó un nivel: se revisa de nuevo
        }
    }

    private void intercambiar(int a, int b) {
        Nodo temporal = monticulo.get(a);
        monticulo.set(a, monticulo.get(b));
        monticulo.set(b, temporal);
    }

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamanio() {
        return monticulo.size();
    }

    /**
     * Muestra el montículo en su forma de arreglo y en su forma de árbol.
     */
    public void mostrarMonticulo() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Arreglo: " + monticulo);
        System.out.println("Árbol:");
        mostrarArbol(0, "", true);
    }

    // Recorre el árbol en preorden dibujando ramas para cada nivel
    private void mostrarArbol(int i, String prefijo, boolean esUltimo) {
        if (i >= monticulo.size()) {
            return;
        }
        String conector = (i == 0) ? "" : (esUltimo ? "└── " : "├── ");
        System.out.println(prefijo + conector + monticulo.get(i));
        String nuevoPrefijo = (i == 0) ? "" : prefijo + (esUltimo ? "    " : "│   ");
        boolean tieneDerecho = hijoDerecho(i) < monticulo.size();
        mostrarArbol(hijoIzquierdo(i), nuevoPrefijo, !tieneDerecho);
        mostrarArbol(hijoDerecho(i), nuevoPrefijo, true);
    }
}
