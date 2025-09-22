package co.udistrital.vista;

import javax.swing.*;
import java.awt.*;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class VistaReglas extends JFrame {

    public JButton continuarButton;

    public VistaReglas() {
        setTitle("Reglas del Juego Mesa Redonda");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Configurar el fondo principal
        getContentPane().setBackground(new Color(250, 245, 230));

        // Crear panel principal con bordes decorativos
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(250, 245, 230));
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(184, 134, 11), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Crear título decorativo
        JLabel tituloLabel = new JLabel("REGLAS DEL JUEGO", JLabel.CENTER);
        tituloLabel.setFont(new Font("Georgia", Font.BOLD, 28));
        tituloLabel.setForeground(new Color(139, 69, 19));
        tituloLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(184, 134, 11)),
                BorderFactory.createEmptyBorder(0, 0, 15, 0)
        ));

        JTextArea areaReglas = new JTextArea() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                // Fondo con gradiente suave
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 250, 240),
                        getWidth(), getHeight(), new Color(245, 235, 220));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };

        areaReglas.setEditable(false);
        areaReglas.setLineWrap(true);
        areaReglas.setWrapStyleWord(true);
        areaReglas.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        areaReglas.setForeground(new Color(75, 55, 35));
        areaReglas.setBackground(new Color(255, 250, 240));
        areaReglas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 180, 140), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        areaReglas.setCaretColor(new Color(139, 69, 19));

        // Texto con formato mejorado
        areaReglas.setText(
                "REGLAS DEL JUEGO MESA REDONDA\n\n"
                + "1. 📜 REGISTRO DE PASTORES\n"
                + "   • Se registran pastores con sus atributos únicos\n"
                + "   • Cada pastor tiene nombre, religión, monedas y seguidores\n\n"
                + "2. 👑 ELECCIÓN DEL PIVOTE\n"
                + "   • Se elige un pivote según criterios establecidos\n"
                + "   • El pivote tiene poderes especiales durante la ronda\n\n"
                + "3. 🔄 SELECCIÓN DEL SUBGRUPO\n"
                + "   • Se selecciona un subgrupo en dirección horaria o antihoraria\n"
                + "   • La dirección afecta la dinámica del juego\n\n"
                + "4. ⚔️ ELIMINACIÓN Y TRANSFERENCIA\n"
                + "   • El pivote elimina a un pastor según criterio específico\n"
                + "   • El pivote obtiene los atributos del pastor eliminado\n\n"
                + "5. 💾 PILA DE ELIMINADOS\n"
                + "   • Los pastores eliminados se apilan en orden\n"
                + "   • Pueden ser salvados posteriormente por el pivote\n\n"
                + "6. 🔄 REDISTRIBUCIÓN DE ATRIBUTOS\n"
                + "   • Al salvar pastores, se reparten atributos equitativamente\n"
                + "   • La redistribución afecta el balance del juego\n\n"
                + "7. 🏆 FIN DEL JUEGO\n"
                + "   • El juego continúa hasta que queda un único pastor\n"
                + "   • El último pastor en pie es declarado ganador\n\n"
                + "🎯 OBJETIVO: Ser el último pastor en pie mediante estrategia y gestión de recursos."
        );

        // Personalizar el scroll pane
        JScrollPane scroll = new JScrollPane(areaReglas);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(210, 180, 140), 1));
        scroll.getViewport().setBackground(new Color(255, 250, 240));

        // Personalizar la barra de scroll - CORREGIDO
        JScrollBar verticalScrollBar = scroll.getVerticalScrollBar();
        verticalScrollBar.setUI(new BasicScrollBarUI() {
            private Color trackColor = new Color(245, 222, 179);
            private Color thumbColor = new Color(184, 134, 11);
            private final Color thumbRolloverColor = new Color(139, 69, 19);

            @Override
            protected void configureScrollBarColors() {
                // CORRECCIÓN: Usar las variables finales directamente
                trackColor = this.trackColor;
                thumbColor = this.thumbColor;
                thumbDarkShadowColor = this.thumbColor;
                thumbLightShadowColor = this.thumbColor;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (isThumbRollover()) {
                    g2.setColor(thumbRolloverColor);
                } else {
                    g2.setColor(thumbColor);
                }

                g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2,
                        thumbBounds.width - 4, thumbBounds.height - 4, 10, 10);
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(trackColor);
                g2.fillRoundRect(trackBounds.x, trackBounds.y,
                        trackBounds.width, trackBounds.height, 5, 5);
            }
        });

        // Crear y personalizar el botón continuar
        continuarButton = new JButton("Continuar al Juego");
        continuarButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        continuarButton.setBackground(new Color(139, 69, 19));
        continuarButton.setForeground(Color.WHITE);
        continuarButton.setFocusPainted(false);
        continuarButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(160, 82, 45), 2),
                BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));
        continuarButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto hover para el botón
        continuarButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                continuarButton.setBackground(new Color(160, 82, 45));
                continuarButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(139, 69, 19), 2),
                        BorderFactory.createEmptyBorder(12, 30, 12, 30)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                continuarButton.setBackground(new Color(139, 69, 19));
                continuarButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(160, 82, 45), 2),
                        BorderFactory.createEmptyBorder(12, 30, 12, 30)
                ));
            }
        });

        // Panel para el botón
        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(new Color(250, 245, 230));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        panelBoton.add(continuarButton);

        // Ensamblar la interfaz
        mainPanel.add(tituloLabel, BorderLayout.NORTH);
        mainPanel.add(scroll, BorderLayout.CENTER);
        mainPanel.add(panelBoton, BorderLayout.SOUTH);

        add(mainPanel);

        // Hacer visible el frame

    }
}
