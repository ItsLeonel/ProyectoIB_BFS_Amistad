package bfsamistad;

/**
 * Clase para almacenar los resultados del algoritmo BFS:
 * - distancias desde el origen
 * - coste computacional (tiempo y contadores)
 */
public class BFSResultado {

    // Distancia mínima en número de aristas desde el origen a cada vértice
    private int[] dist;

    // Tiempo total de ejecución del BFS en nanosegundos
    private long tiempoNano;

    // Cantidad de vértices procesados (desencolados)
    private int visitados;

    // Cantidad de vecinos examinados (aprox. aristas exploradas)
    private int exploradas;

    public BFSResultado(int[] dist, long tiempoNano, int visitados, int exploradas) {
        this.dist = dist;
        this.tiempoNano = tiempoNano;
        this.visitados = visitados;
        this.exploradas = exploradas;
    }

    public int[] getDist() {
        return dist;
    }

    public long getTiempoNano() {
        return tiempoNano;
    }

    public int getVisitados() {
        return visitados;
    }

    public int getExploradas() {
        return exploradas;
    }

    // Método de ayuda: tiempo en milisegundos
    public double getTiempoMilis() {
        return tiempoNano / 1_000_000.0;
    }
}










