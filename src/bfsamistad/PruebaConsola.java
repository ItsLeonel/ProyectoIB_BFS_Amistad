package bfsamistad;

public class PruebaConsola {

    public static void main(String[] args) {
        // Grafo de ejemplo con 6 personas (0..5)
        GrafoAmistad g = new GrafoAmistad(6);

        // Agregamos algunas amistades
        g.agregarAmistad(0, 1);
        g.agregarAmistad(0, 2);
        g.agregarAmistad(1, 3);
        g.agregarAmistad(3, 4);
        g.agregarAmistad(4, 5);

        // Mostramos la lista de adyacencia
        System.out.println(g.toListaAdyacenciaComoTexto());

        int origen = 0;
        BFSResultado res = g.bfs(origen);

        System.out.println("Grado de amistad desde " + origen + ":");
        int[] dist = res.getDist();
        for (int i = 0; i < dist.length; i++) {
            System.out.println("Persona " + i + " -> " + dist[i]);
        }

        System.out.println("\n--- Coste computacional ---");
        System.out.println("Vértices visitados: " + res.getVisitados());
        System.out.println("Vecinos explorados: " + res.getExploradas());
        System.out.println("Tiempo de ejecución: " + res.getTiempoMilis() + " ms");
    }
}
