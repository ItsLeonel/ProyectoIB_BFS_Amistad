package bfsamistad;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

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
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz gráfica en Swing para el proyecto de grado de amistad (BFS).
 */
public class VentanaBFSAmistad extends JFrame {

    private JTextField txtNumPersonas;
    private PanelGrafo panelDibujo;
    private JTextArea txtAmistades;
    private JTextArea txtGrafo;
    private JTextField txtOrigen;

    // NUEVO: tabla para resultados
    private JTable tablaResultados;
    private DefaultTableModel modeloResultados;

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

        // ===== PALETA DARK (negros y grises) =====
        Color fondoVentana = new Color(15, 15, 15);
        Color fondoPanel   = new Color(32, 32, 32);
        Color fondoCampo   = new Color(24, 24, 24);
        Color textoClaro   = new Color(230, 230, 230);
        Color textoSuave   = new Color(190, 190, 190);
        Color botonFondo   = new Color(60, 60, 60);
        Color botonBorde   = new Color(90, 90, 90);

        getContentPane().setBackground(fondoVentana);

        // =========================
        // Panel izquierdo: configuración del grafo
        // =========================
        JPanel panelIzquierdo = new JPanel(new BorderLayout(5, 5));
        panelIzquierdo.setBackground(fondoVentana);

        JPanel panelConfig = new JPanel(new GridLayout(0, 1, 5, 5));
        panelConfig.setBackground(fondoPanel);
        panelConfig.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTituloConfig = new JLabel("Configuración del grafo");
        lblTituloConfig.setFont(lblTituloConfig.getFont().deriveFont(14f));
        lblTituloConfig.setForeground(textoClaro);

        JLabel lblNumPersonas = new JLabel("Número de personas:");
        lblNumPersonas.setForeground(textoSuave);

        txtNumPersonas = new JTextField();
        txtNumPersonas.setBackground(fondoCampo);
        txtNumPersonas.setForeground(textoClaro);
        txtNumPersonas.setCaretColor(textoClaro);
        txtNumPersonas.setBorder(BorderFactory.createLineBorder(botonBorde));
        txtNumPersonas.setPreferredSize(new Dimension(10, 5)); // un poco más pequeña

        JLabel lblAmistades = new JLabel("Amistades:");
        lblAmistades.setForeground(textoSuave);

        // Área de amistades MÁS GRANDE
        txtAmistades = new JTextArea(12, 22); // más filas y columnas
        txtAmistades.setText("0 1\n0 2\n1 3\n3 4\n4 5");
        txtAmistades.setBackground(fondoCampo);
        txtAmistades.setForeground(textoClaro);
        txtAmistades.setCaretColor(textoClaro);
        txtAmistades.setBorder(BorderFactory.createLineBorder(botonBorde));

        JScrollPane scrollAmistades = new JScrollPane(txtAmistades);
        scrollAmistades.setPreferredSize(new Dimension(230, 210)); // más ancho y alto

        // Botones (se usarán en el panel derecho, pero los creamos aquí)
        btnCrearGrafo = new JButton("Crear grafo");
        btnCargarAmistades = new JButton("Cargar amistades");
        btnEjecutarBFS = new JButton("Calcular grado de amistad");

        Dimension tamBoton = new Dimension(180, 32);
        JButton[] todosBotones = { btnCrearGrafo, btnCargarAmistades, btnEjecutarBFS };
        for (JButton b : todosBotones) {
            b.setPreferredSize(tamBoton);
            b.setBackground(botonFondo);
            b.setForeground(textoClaro);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createLineBorder(botonBorde));
        }

        panelConfig.add(lblNumPersonas);
        panelConfig.add(txtNumPersonas);
        panelConfig.add(lblAmistades);
        panelConfig.add(scrollAmistades);

        panelIzquierdo.add(lblTituloConfig, BorderLayout.NORTH);
        panelIzquierdo.add(panelConfig, BorderLayout.CENTER);
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // =========================
        // Panel central: lista de adyacencia + dibujo
        // =========================
        JPanel panelCentro = new JPanel(new BorderLayout(5, 5));
        panelCentro.setBackground(fondoVentana);

        JLabel lblTituloGrafo = new JLabel("Lista de amistades (grafo):");
        lblTituloGrafo.setFont(lblTituloGrafo.getFont().deriveFont(14f));
        lblTituloGrafo.setForeground(textoClaro);

        // Texto
        txtGrafo = new JTextArea(15, 30);
        txtGrafo.setEditable(false);
        txtGrafo.setBackground(fondoCampo);
        txtGrafo.setForeground(textoClaro);
        txtGrafo.setBorder(BorderFactory.createLineBorder(botonBorde));
        JScrollPane scrollGrafo = new JScrollPane(txtGrafo);

        // Panel gráfico
        panelDibujo = new PanelGrafo();
        panelDibujo.setBackground(fondoPanel);

        // Pestañas
        javax.swing.JTabbedPane tabs = new javax.swing.JTabbedPane();
        tabs.addTab("Lista de Adyacencia", scrollGrafo);
        tabs.addTab("Gráfico", panelDibujo);
        tabs.setBackground(fondoPanel);
        tabs.setForeground(textoClaro);

        panelCentro.add(lblTituloGrafo, BorderLayout.NORTH);
        panelCentro.add(tabs, BorderLayout.CENTER);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // =========================
        // Panel derecho: acciones + BFS
        // =========================
        JPanel panelDerecho = new JPanel(new BorderLayout(5, 5));
        panelDerecho.setBackground(fondoVentana);

        JPanel panelBFS = new JPanel(new GridLayout(0, 1, 5, 5));
        panelBFS.setBackground(fondoPanel);
        panelBFS.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTituloBFS = new JLabel("Acciones y BFS");
        lblTituloBFS.setFont(lblTituloBFS.getFont().deriveFont(14f));
        lblTituloBFS.setForeground(textoClaro);

        // Subtítulo para acciones de grafo
        JLabel lblAcciones = new JLabel("Acciones sobre el grafo:");
        lblAcciones.setForeground(textoSuave);

        JLabel lblOrigen = new JLabel("Persona origen:");
        lblOrigen.setForeground(textoSuave);

        txtOrigen = new JTextField();
        txtOrigen.setBackground(fondoCampo);
        txtOrigen.setForeground(textoClaro);
        txtOrigen.setCaretColor(textoClaro);
        txtOrigen.setBorder(BorderFactory.createLineBorder(botonBorde));

        // Orden en el panel derecho:
        //  - Crear grafo
        //  - Cargar amistades
        //  - Persona origen
        //  - Calcular BFS
        panelBFS.add(lblAcciones);
        panelBFS.add(btnCrearGrafo);
        panelBFS.add(btnCargarAmistades);
        panelBFS.add(lblOrigen);
        panelBFS.add(txtOrigen);
        panelBFS.add(btnEjecutarBFS);

        panelDerecho.add(lblTituloBFS, BorderLayout.NORTH);
        panelDerecho.add(panelBFS, BorderLayout.CENTER);
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // =========================
        // Panel inferior: resultados en TABLA + coste computacional
        
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
        panelInferior.setBackground(fondoVentana);

        // altura preferida más pequeña para todo el panel inferior
        panelInferior.setPreferredSize(new Dimension(0, 160)); // antes ocupaba mucho más

        JLabel lblTituloResultados = new JLabel("Resultados de BFS:");
        lblTituloResultados.setFont(lblTituloResultados.getFont().deriveFont(15f));
        lblTituloResultados.setForeground(textoClaro);

        // --- tabla de resultados ---
        String[] columnas = {"Persona", "Grado de amistad"};
        modeloResultados = new DefaultTableModel(columnas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
        return false;
        }
        };
        tablaResultados = new JTable(modeloResultados);
        tablaResultados.setBackground(fondoCampo);
        tablaResultados.setForeground(textoClaro);
        tablaResultados.setGridColor(new Color(70, 70, 70));
        tablaResultados.getTableHeader().setBackground(new Color(45, 45, 45));
        tablaResultados.getTableHeader().setForeground(textoClaro);

        JScrollPane scrollTabla = new JScrollPane(tablaResultados);
        // <<< aquí controlas lo “alta” que es la tabla >>>
        scrollTabla.setPreferredSize(new Dimension(0, 90));   // prueba 80–120 hasta que te guste

        JPanel panelCoste = new JPanel(new GridLayout(1, 3, 10, 5));
        panelCoste.setBackground(fondoVentana);
        lblTiempo = new JLabel("Tiempo: -");
        lblVisitados = new JLabel("Visitados: -");
        lblExploradas = new JLabel("Exploradas: -");

        lblTiempo.setForeground(textoSuave);
        lblVisitados.setForeground(textoSuave);
        lblExploradas.setForeground(textoSuave);

        panelCoste.add(lblTiempo);
        panelCoste.add(lblVisitados);
        panelCoste.add(lblExploradas);

        panelInferior.add(lblTituloResultados, BorderLayout.NORTH);
        panelInferior.add(scrollTabla, BorderLayout.CENTER);
        panelInferior.add(panelCoste, BorderLayout.SOUTH);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // =========================
        // Añadir todo al frame
        // =========================
        add(panelIzquierdo, BorderLayout.WEST);
        add(panelCentro, BorderLayout.CENTER);
        add(panelDerecho, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(1050, 600));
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
            if (panelDibujo != null) {
                panelDibujo.setGrafo(grafo, null);  // sin distancias todavía
            }

            txtGrafo.setText("Grafo creado con " + n + " personas (índices 0.." + (n - 1) + ").");

            // limpiar resultados
            modeloResultados.setRowCount(0);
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
        if (panelDibujo != null) {
            panelDibujo.setGrafo(grafo, null);  // grafo con aristas, sin distancias
        }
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

            // Llenar tabla en lugar de texto
            modeloResultados.setRowCount(0);
            for (int i = 0; i < dist.length; i++) {
                String grado;
                if (dist[i] == -1) {
                    grado = "∞ (no alcanzable)";
                } else {
                    grado = String.valueOf(dist[i]);
                }
                modeloResultados.addRow(new Object[]{i, grado});
            }

            if (panelDibujo != null) {
            panelDibujo.setGrafo(grafo, dist, origen); // pasamos también el origen
            }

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


