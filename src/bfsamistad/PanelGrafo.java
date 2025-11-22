package bfsamistad;

import java.awt.*;
import java.util.*;
import javax.swing.*;

/**
 * Panel que dibuja el grafo y colorea los nodos según el grado de amistad (distancia BFS).
 * - Si no hay BFS aún: distribución circular.
 * - Si hay distancias: distribución por niveles (tipo árbol).
 *
 * Colores:
 *   dist = 0  -> verde (origen)
 *   dist = 1  -> azul
 *   dist = 2  -> amarillo
 *   dist >= 3 -> naranja
 *   dist = -1 -> rojo (no alcanzable / aislado desde el origen)
 */
public class PanelGrafo extends JPanel {

    private GrafoAmistad grafo;
    private int[] distancias;   // puede ser null
    private int origen = -1;    // índice del nodo origen (solo informativo)

    public PanelGrafo() {
        setBackground(new Color(32, 32, 32));
    }

    // Versión antigua (compatibilidad): sin origen explícito
    public void setGrafo(GrafoAmistad grafo, int[] distancias) {
        setGrafo(grafo, distancias, -1);
    }

    // Versión nueva: con origen
    public void setGrafo(GrafoAmistad grafo, int[] distancias, int origen) {
        this.grafo = grafo;
        this.distancias = distancias;
        this.origen = origen;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (grafo == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        int n = grafo.getNumeroPersonas();
        if (n == 0) return;

        int w = getWidth();
        int h = getHeight();
        int margin = 50;
        int radius = 18;

        // Mapa: nodo -> posición en pantalla
        Map<Integer, Point> posiciones = new HashMap<>();

        if (distancias != null && origen >= 0) {
            // ======= Distribución tipo árbol por niveles (según distancias) =======
            int maxDist = -1;
            for (int d : distancias) {
                if (d > maxDist) maxDist = d;
            }

            // Lista de nodos por nivel (0..maxDist)
            java.util.List<java.util.List<Integer>> niveles = new ArrayList<>();
            for (int d = 0; d <= maxDist; d++) {
                niveles.add(new ArrayList<>());
            }
            java.util.List<Integer> noAlcanzables = new ArrayList<>();

            for (int i = 0; i < distancias.length; i++) {
                int d = distancias[i];
                if (d >= 0) {
                    niveles.get(d).add(i);
                } else {
                    noAlcanzables.add(i);
                }
            }

            int nivelesEfectivos = Math.max(1, maxDist + 1);
            int espacioVertical = (h - 2 * margin) / nivelesEfectivos;

            // Para cada nivel d colocamos los nodos en una fila horizontal
            for (int d = 0; d <= maxDist; d++) {
                java.util.List<Integer> nivel = niveles.get(d);
                if (nivel.isEmpty()) continue;

                int y = margin + d * espacioVertical;
                int k = nivel.size();
                int espacioHorizontal = (w - 2 * margin) / (k + 1);

                for (int j = 0; j < k; j++) {
                    int x = margin + (j + 1) * espacioHorizontal;
                    posiciones.put(nivel.get(j), new Point(x, y));
                }
            }

            // Nodos no alcanzables: fila especial al fondo
            if (!noAlcanzables.isEmpty()) {
                int y = h - margin;
                int k = noAlcanzables.size();
                int espacioHorizontal = (w - 2 * margin) / (k + 1);
                for (int j = 0; j < k; j++) {
                    int x = margin + (j + 1) * espacioHorizontal;
                    posiciones.put(noAlcanzables.get(j), new Point(x, y));
                }
            }

        } else {
            // ======= Distribución circular por defecto =======
            int cx = w / 2;
            int cy = h / 2;
            int radio = Math.min(w, h) / 2 - margin;

            for (int i = 0; i < n; i++) {
                double ang = 2 * Math.PI * i / n;
                int x = (int) (cx + radio * Math.cos(ang));
                int y = (int) (cy + radio * Math.sin(ang));
                posiciones.put(i, new Point(x, y));
            }
        }

        // ======= Dibujar aristas (líneas) =======
        g2.setStroke(new BasicStroke(2f));
        g2.setColor(new Color(200, 200, 200));

        for (int u = 0; u < n; u++) {
            java.util.List<Integer> vecinos = grafo.getVecinos(u);
            Point pu = posiciones.get(u);
            if (pu == null) continue;

            for (int v : vecinos) {
                if (v <= u) continue; // evitar dibujar dos veces la misma arista
                Point pv = posiciones.get(v);
                if (pv == null) continue;
                g2.drawLine(pu.x, pu.y, pv.x, pv.y);
            }
        }

        // ======= Dibujar nodos =======
        for (int i = 0; i < n; i++) {
            Point p = posiciones.get(i);
            if (p == null) continue;

            Color colorNodo = colorPorDistancia(i);

            // círculo relleno
            g2.setColor(colorNodo);
            g2.fillOval(p.x - radius, p.y - radius, 2 * radius, 2 * radius);

            // borde
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(p.x - radius, p.y - radius, 2 * radius, 2 * radius);

            // etiqueta con el número de persona
            String texto = String.valueOf(i);
            FontMetrics fm = g2.getFontMetrics();
            int tx = p.x - fm.stringWidth(texto) / 2;
            int ty = p.y + fm.getAscent() / 2;
            g2.drawString(texto, tx, ty);
        }
    }

    /**
     * Devuelve el color para un nodo según su distancia.
     */
    private Color colorPorDistancia(int nodo) {
        if (distancias == null || nodo < 0 || nodo >= distancias.length) {
            // Sin BFS: todos amarillos suaves
            return new Color(241, 196, 15);
        }

        int d = distancias[nodo];

        if (d == -1) {
            // no alcanzable / aislado
            return new Color(192, 57, 43); // rojo oscuro
        }
        if (d == 0) {
            return new Color(46, 204, 113); // verde origen
        }
        if (d == 1) {
            return new Color(52, 152, 219); // azul
        }
        if (d == 2) {
            return new Color(241, 196, 15); // amarillo
        }
        // d >= 3
        return new Color(230, 126, 34); // naranja
    }
}
