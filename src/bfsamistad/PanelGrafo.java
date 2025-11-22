package bfsamistad;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class PanelGrafo extends JPanel {

    private GrafoAmistad grafo;
    private int[] distancias; // para colorear por BFS

    public void setGrafo(GrafoAmistad grafo, int[] distancias) {
        this.grafo = grafo;
        this.distancias = distancias;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (grafo == null) {
            g.drawString("Crea el grafo y ejecuta BFS para verlo aquí.", 20, 20);
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int n = grafo.getNumeroPersonas();
        if (n == 0) return;

        int w = getWidth();
        int h = getHeight();

        int radio = Math.min(w, h) / 2 - 60;
        int centroX = w / 2;
        int centroY = h / 2;

        Point[] posiciones = new Point[n];
        for (int i = 0; i < n; i++) {
            double ang = 2 * Math.PI * i / n;
            int x = (int) (centroX + radio * Math.cos(ang));
            int y = (int) (centroY + radio * Math.sin(ang));
            posiciones[i] = new Point(x, y);
        }

        // Dibujar aristas
        g2.setStroke(new BasicStroke(2f));
        g2.setColor(new Color(180, 180, 180));

        java.util.List<Integer>[] adj = grafo.getAdyacencia();
        for (int u = 0; u < n; u++) {
            for (int v : adj[u]) {
                // Para no dibujar la arista dos veces, solo si u < v
                if (u < v) {
                    Point pu = posiciones[u];
                    Point pv = posiciones[v];
                    g2.drawLine(pu.x, pu.y, pv.x, pv.y);
                }
            }
        }

        // Dibujar nodos
        int nodoR = 26;
        for (int i = 0; i < n; i++) {
            Point p = posiciones[i];

            Color colorNodo = Color.WHITE;
            if (distancias != null) {
                if (distancias[i] == -1) {
                    colorNodo = Color.LIGHT_GRAY;      // no alcanzable
                } else if (distancias[i] == 0) {
                    colorNodo = new Color(102, 204, 0); // origen (verde)
                } else {
                    colorNodo = new Color(255, 204, 0); // resto (amarillo)
                }
            }

            g2.setColor(colorNodo);
            g2.fillOval(p.x - nodoR / 2, p.y - nodoR / 2, nodoR, nodoR);

            g2.setColor(Color.DARK_GRAY);
            g2.drawOval(p.x - nodoR / 2, p.y - nodoR / 2, nodoR, nodoR);

            String etiqueta = String.valueOf(i);
            FontMetrics fm = g2.getFontMetrics();
            int tx = p.x - fm.stringWidth(etiqueta) / 2;
            int ty = p.y + fm.getAscent() / 2 - 2;
            g2.drawString(etiqueta, tx, ty);
        }
    }
}
