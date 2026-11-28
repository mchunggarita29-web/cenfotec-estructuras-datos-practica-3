import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Punto de entrada del programa. Ofrece un menú de consola para utilizar
 * todas las operaciones del montículo mínimo.
 */
public class Main {

    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        // Se crea el montículo vacío con el que trabajará el menú
        MinHeap monticulo = new MinHeap();

        System.out.println("=== Práctica 3: Montículo mínimo (min-heap) ===");

        // Se ejecuta el menú hasta que el usuario decida salir
        menu(monticulo);

        System.out.println("Programa finalizado.");
    }

    /**
     * Muestra las opciones disponibles y ejecuta la seleccionada
     * hasta que el usuario elija salir.
     */
    private static void menu(MinHeap monticulo) {
        int opcion;
        do {
            System.out.println();
            System.out.println("----------------- MENÚ -----------------");
            System.out.println("1. Insertar un elemento");
            System.out.println("2. Consultar la cima (peek)");
            System.out.println("3. Eliminar el mínimo");
            System.out.println("4. Construir montículo a partir de un arreglo (heapify)");
            System.out.println("5. Mostrar el montículo");
            System.out.println("0. Salir");
            System.out.println("----------------------------------------");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> opcionInsertar(monticulo);
                case 2 -> opcionPeek(monticulo);
                case 3 -> opcionEliminarMin(monticulo);
                case 4 -> opcionHeapify(monticulo);
                case 5 -> monticulo.mostrarMonticulo();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida. Elija un número entre 0 y 5.");
            }
        } while (opcion != 0);
    }

    private static void opcionInsertar(MinHeap monticulo) {
        int llave = leerEntero("Llave (número entero): ");
        String dato = leerTexto("Dato asociado (opcional, Enter para omitir): ");
        monticulo.insertar(llave, dato);
        System.out.println("Elemento insertado. Cima actual: " + monticulo.peek());
    }

    private static void opcionPeek(MinHeap monticulo) {
        Nodo cima = monticulo.peek();
        System.out.println(cima == null ? "El montículo está vacío." : "Cima: " + cima);
    }

    private static void opcionEliminarMin(MinHeap monticulo) {
        Nodo minimo = monticulo.eliminarMin();
        if (minimo == null) {
            System.out.println("El montículo está vacío, no hay nada que eliminar.");
        } else {
            System.out.println("Elemento eliminado: " + minimo + " | Elementos restantes: " + monticulo.tamanio());
        }
    }

    private static void opcionHeapify(MinHeap monticulo) {
        System.out.println("Ingrese las llaves separadas por comas o espacios (ej: 9, 4, 7, 1, 4).");
        System.out.println("Atención: el contenido actual del montículo será reemplazado.");
        List<Nodo> arreglo = leerArreglo();
        if (arreglo.isEmpty()) {
            System.out.println("No se ingresó ningún valor. El montículo no fue modificado.");
            return;
        }
        System.out.println("Arreglo recibido: " + arreglo);
        monticulo.heapify(arreglo);
        System.out.println("Montículo construido:");
        monticulo.mostrarMonticulo();
    }

    // ----------------- Lectura y validación de entradas -----------------

    /**
     * Solicita un número entero y lo vuelve a pedir mientras la entrada no sea válida.
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida: \"" + texto + "\". Debe ingresar un número entero.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        if (!entrada.hasNextLine()) { // Fin de la entrada estándar: se termina de forma ordenada
            System.out.println();
            System.out.println("Programa finalizado.");
            System.exit(0);
        }
        return entrada.nextLine().trim();
    }

    /**
     * Lee una lista de llaves; repite la solicitud si alguna no es un entero válido.
     */
    private static List<Nodo> leerArreglo() {
        while (true) {
            String linea = leerTexto("Llaves: ");
            List<Nodo> arreglo = new ArrayList<>();
            boolean valido = true;
            for (String parte : linea.split("[,\\s]+")) {
                if (parte.isEmpty()) {
                    continue;
                }
                try {
                    arreglo.add(new Nodo(Integer.parseInt(parte), ""));
                } catch (NumberFormatException e) {
                    System.out.println("Valor no válido: \"" + parte + "\". Ingrese solo números enteros.");
                    valido = false;
                    break;
                }
            }
            if (valido) {
                return arreglo;
            }
        }
    }
}
