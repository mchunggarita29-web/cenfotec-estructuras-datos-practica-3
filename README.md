# Práctica 3 — Montículo mínimo (min-heap)

Universidad CENFOTEC — Estructuras de Datos (SOFT-10) — C3-2026
Docente: Romario Salas Cerdas
Estudiante: Mathias Chung Garita

Implementación de un montículo mínimo en Java sobre un `ArrayList`, donde la
casilla 0 es la cima y, para un nodo en el índice `i`, sus hijos están en
`2i + 1` y `2i + 2` y su padre en `(i - 1) / 2`. Se permiten llaves duplicadas.

## Estructura

- `src/Nodo.java` — elemento del montículo (llave numérica + dato asociado).
- `src/MinHeap.java` — montículo mínimo: `insertar()`, `eliminarMin()`, `peek()`,
  `heapify()` y los métodos recursivos `upHeapify()` y `downHeapify()`.
- `src/Main.java` — `main()` y menú interactivo por consola con validación de entradas.
- `Dijkstra_y_monticulos.txt` — explicación de la aplicación de los montículos
  al algoritmo de Dijkstra.

## Cómo ejecutar

```bash
cd src
javac *.java
java Main
```

El menú permite insertar elementos, consultar la cima, eliminar el mínimo,
construir un montículo a partir de un arreglo desordenado (heapify) y mostrar
el montículo tanto en forma de arreglo como en forma de árbol.
