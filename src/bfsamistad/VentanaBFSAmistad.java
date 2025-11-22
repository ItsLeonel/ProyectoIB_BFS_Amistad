package bfsamistad;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Interfaz gráfica en Swing para el proyecto de grado de amistad (BFS).
 */
public class VentanaBFSAmistad extends JFrame {

    private JTextField txtNumPersonas;
    private JTextArea txtAmistades;
    private JTextArea txtGrafo;
    private JTextField txtOrigen;
    private JTextArea txtResultados;
    private JLabel lblTiempo;
    private JLabel lblVisitados;
    private JLabel lblExploradas;

    private JButton btnCrearGrafo;
    private JButton btnCargarAmistades;
    private JButton btnEjecutarBFS;

    // Modelo
    private GrafoAmistad grafo;

    public VentanaBFSAmistad() {
        setTitle("Proyecto IB - Grado de Amistad (BFS) - Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Panel izquierdo: configuración del grafo
        JPanel panelIzquierdo = new JPanel(new BorderLayout(5, 5));
        JPanel panelConfig = new JPanel(new GridLayout(0, 1, 5, 5));

        JLabel lblTituloConfig = new JLabel("Configuración del grafo");
        lblTituloConfig.setFont(lblTituloConfig.getFont().deriveFont(14f));

        panelConfig.add(new JLabel("Número de personas:"));
        txtNumPersonas = new JTextField();
        panelConfig.add(txtNumPersonas);

        panelConfig.add(new JLabel("Amistades (u v por línea):"));
        txtAmistades = new JTextArea(8, 15);
        txtAmistades.setText("0 1\n0 2\n1 3\n3 4\n4 5");
        JScrollPane scrollAmistades = new JScrollPane(txtAmistades);
        panelConfig.add(scrollAmistades);

        btnCrearGrafo = new JButton("Crear grafo");
        btnCargarAmistades = new JButton("Cargar amistades");
        panelConfig.add(btnCrearGrafo);
        panelConfig.add(btnCargarAmistades);

        panelIzquierdo.add(lblTituloConfig, BorderLayout.NORTH);
        panelIzquierdo.add(panelConfig, BorderLayout.CENTER);
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Panel central: lista de adyacencia
        JPanel panelCentro = new JPanel(new BorderLayout(5, 5));
        JLabel lblTituloGrafo = new JLabel("Lista de amistades (grafo):");
        lblTituloGrafo.setFont(lblTituloGrafo.getFont().deriveFont(14f));

        txtGrafo = new JTextArea(15, 30);
        txtGrafo.setEditable(false);
        JScrollPane scrollGrafo = new JScrollPane(txtGrafo);

        panelCentro.add(lblTituloGrafo, BorderLayout.NORTH);
        panelCentro.add(scrollGrafo, BorderLayout.CENTER);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Panel derecho: ejecución BFS
        JPanel panelDerecho = new JPanel(new BorderLayout(5, 5));
        JPanel panelBFS = new JPanel(new GridLayout(0, 1, 5, 5));

        JLabel lblTituloBFS = new JLabel("BFS - Grado de amistad");
        lblTituloBFS.setFont(lblTituloBFS.getFont().deriveFont(14f));

        panelBFS.add(new JLabel("Persona origen:"));
        txtOrigen = new JTextField();
        panelBFS.add(txtOrigen);

        btnEjecutarBFS = new JButton("Calcular grado de amistad");
        panelBFS.add(btnEjecutarBFS);

        panelDerecho.add(lblTituloBFS, BorderLayout.NORTH);
        panelDerecho.add(panelBFS, BorderLayout.CENTER);
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Panel inferior: resultados y coste computacional
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
        JLabel lblTituloResultados = new JLabel("Resultados de BFS:");
        lblTituloResultados.setFont(lblTituloResultados.getFont().deriveFont(14f));

        txtResultados = new JTextArea(6, 80);
        txtResultados.setEditable(false);
        JScrollPane scrollResultados = new JScrollPane(txtResultados);

        JPanel panelCoste = new JPanel(new GridLayout(1, 3, 10, 5));
        lblTiempo = new JLabel("Tiempo: -");
        lblVisitados = new JLabel("Visitados: -");
        lblExploradas = new JLabel("Exploradas: -");
        panelCoste.add(lblTiempo);
        panelCoste.add(lblVisitados);
        panelCoste.add(lblExploradas);

        panelInferior.add(lblTituloResultados, BorderLayout.NORTH);
        panelInferior.add(scrollResultados, BorderLayout.CENTER);
        panelInferior.add(panelCoste, BorderLayout.SOUTH);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        add(panelIzquierdo, BorderLayout.WEST);
        add(panelCentro, BorderLayout.CENTER);
        add(panelDerecho, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(1000, 600));
        pack();
        setLocationRelativeTo(null); // centrar

        inicializarEventos();
    }

    private void inicializarEventos() {
        btnCrearGrafo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearGrafo();
            }
        });

        btnCargarAmistades.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarAmistades();
            }
        });

        btnEjecutarBFS.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBFS();
            }
        });
    }

    private void crearGrafo() {
        try {
            String texto = txtNumPersonas.getText().trim();
            if (texto.isEmpty()) {
                mostrarMensaje("Dato faltante", "Ingrese el número de personas.");
                return;
            }

            int n = Integer.parseInt(texto);
            if (n <= 0) {
                mostrarMensaje("Valor inválido", "El número de personas debe ser mayor que cero.");
                return;
            }

            grafo = new GrafoAmistad(n);

            txtGrafo.setText("Grafo creado con " + n + " personas (índices 0.." + (n - 1) + ").");
            txtResultados.setText("");
            lblTiempo.setText("Tiempo: -");
            lblVisitados.setText("Visitados: -");
            lblExploradas.setText("Exploradas: -");

        } catch (NumberFormatException ex) {
            mostrarMensaje("Formato incorrecto", "El número de personas debe ser un entero.");
        }
    }

    private void cargarAmistades() {
        if (grafo == null) {
            mostrarMensaje("Grafo no creado", "Primero cree el grafo indicando el número de personas.");
            return;
        }

        String texto = txtAmistades.getText();
        if (texto.trim().isEmpty()) {
            mostrarMensaje("Dato faltante", "Ingrese las amistades (pares u v por línea).");
            return;
        }

        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            String[] partes = linea.split("\\s+");
            if (partes.length < 2) {
                System.out.println("Línea ignorada (no tiene dos números): " + linea);
                continue;
            }

            try {
                int u = Integer.parseInt(partes[0]);
                int v = Integer.parseInt(partes[1]);
                grafo.agregarAmistad(u, v);
            } catch (NumberFormatException ex) {
                System.out.println("Línea ignorada (no son enteros): " + linea);
            }
        }

        txtGrafo.setText(grafo.toListaAdyacenciaComoTexto());
    }

    private void ejecutarBFS() {
        if (grafo == null) {
            mostrarMensaje("Grafo no creado", "Primero cree el grafo e ingrese las amistades.");
            return;
        }

        try {
            String textoOrigen = txtOrigen.getText().trim();
            if (textoOrigen.isEmpty()) {
                mostrarMensaje("Dato faltante", "Ingrese la persona origen (un índice).");
                return;
            }

            int origen = Integer.parseInt(textoOrigen);
            if (origen < 0 || origen >= grafo.getNumeroPersonas()) {
                mostrarMensaje("Índice inválido",
                        "La persona origen debe estar entre 0 y " + (grafo.getNumeroPersonas() - 1) + ".");
                return;
            }

            BFSResultado res = grafo.bfs(origen);
            int[] dist = res.getDist();

            StringBuilder sb = new StringBuilder();
            sb.append("Grado de amistad desde ").append(origen).append(":\n");
            for (int i = 0; i < dist.length; i++) {
                sb.append("Persona ").append(i).append(" -> ");
                if (dist[i] == -1) {
                    sb.append("no alcanzable");
                } else {
                    sb.append(dist[i]);
                }
                sb.append("\n");
            }

            txtResultados.setText(sb.toString());

            lblTiempo.setText(String.format("Tiempo: %.4f ms", res.getTiempoMilis()));
            lblVisitados.setText("Visitados: " + res.getVisitados());
            lblExploradas.setText("Exploradas: " + res.getExploradas());

        } catch (NumberFormatException ex) {
            mostrarMensaje("Formato incorrecto", "La persona origen debe ser un entero.");
        }
    }

    private void mostrarMensaje(String titulo, String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaBFSAmistad().setVisible(true));
    }
}
