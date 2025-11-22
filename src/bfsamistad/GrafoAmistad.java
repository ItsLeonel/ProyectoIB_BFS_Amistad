package bfsamistad;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Representa un grafo no dirigido y no ponderado de "amistades".
 * Cada vértice es una persona identificada por un índice entero 0..n-1.
 */
public class GrafoAmistad {

    private int n;                      // número de personas (vértices)
    private List<Integer>[] adj;        // lista de adyacencia

    /**
     * Crea un grafo con n personas (0..n-1) sin amistades iniciales.
     */
    @SuppressWarnings("unchecked")
    public GrafoAmistad(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("El número de personas debe ser positivo");
        }

        this.n = n;
        adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    public int getNumeroPersonas() {
        return n;
    }

    /**
     * Agrega una amistad bidireccional entre u y v.
     */
    public void agregarAmistad(int u, int v) {
        if (!esIndiceValido(u) || !esIndiceValido(v)) {
            System.out.println("Índices fuera de rango: (" + u + ", " + v + ")");
            return;
        }
        if (u == v) {
            System.out.println("No se agregan amistades de una persona consigo misma (" + u + ")");
            return;
        }

        // Evitamos duplicados simples
        if (!adj[u].contains(v)) {
            adj[u].add(v);
        }
        if (!adj[v].contains(u)) {
            adj[v].add(u);
        }
    }

    private boolean esIndiceValido(int x) {
        return x >= 0 && x < n;
    }

    /**
     * Devuelve una representación en texto de la lista de adyacencia del grafo,
     * útil para mostrar en consola o en un TextArea en la GUI.
     */
    public String toListaAdyacenciaComoTexto() {
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de amistades (lista de adyacencia):\n");
        for (int i = 0; i < n; i++) {
            sb.append("Persona ").append(i).append(" -> ");
            for (int j = 0; j < adj[i].size(); j++) {
                sb.append(adj[i].get(j));
                if (j < adj[i].size() - 1) {
                    sb.append(" ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Ejecuta BFS desde el vértice origen para calcular:
     * - distancias mínimas (grado de amistad)
     * - coste computacional (tiempo, vértices visitados, vecinos explorados)
     */
    public BFSResultado bfs(int origen) {
        if (!esIndiceValido(origen)) {
            throw new IllegalArgumentException("Índice de origen fuera de rango: " + origen);
        }

        int[] dist = new int[n];
        boolean[] visitado = new boolean[n];

        // Inicializamos distancias con -1 (no visitado)
        Arrays.fill(dist, -1);

        Queue<Integer> cola = new LinkedList<>();

        dist[origen] = 0;
        visitado[origen] = true;
        cola.add(origen);

        int visitados = 0;
        int exploradas = 0;

        long inicio = System.nanoTime();

        while (!cola.isEmpty()) {
            int u = cola.poll();
            visitados++;

            for (int w : adj[u]) {
                exploradas++;
                if (!visitado[w]) {
                    visitado[w] = true;
                    dist[w] = dist[u] + 1;
                    cola.add(w);
                }
            }
        }

        long fin = System.nanoTime();
        long tiempoTotal = fin - inicio;

        return new BFSResultado(dist, tiempoTotal, visitados, exploradas);
    }

    /**
     * NUEVO: devuelve la lista de vecinos (amistades) de una persona u.
     * Lo usamos en PanelGrafo para dibujar las aristas.
     */
    public List<Integer> getVecinos(int u) {
        if (!esIndiceValido(u)) {
            // índice inválido → lista vacía para evitar NullPointerException
            return Collections.emptyList();
        }
        return adj[u];
    }

    /**
     * Devuelve la estructura completa de adyacencia por si la necesitas
     * en otras partes del proyecto.
     */
    public List<Integer>[] getAdyacencia() {
        return adj;
    }
}
