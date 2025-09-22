package co.udistrital.vista;

import co.udistrital.model.Pastor;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import co.udistrital.vista.*;

public class PanelMesaRedonda extends JPanel {

    private List<Pastor> pastores = new ArrayList<>();
    private Pastor pivote = null;
    private Set<Pastor> subgrupo = new HashSet<>(); // pastores resaltados

    public void setSubgrupo(List<Pastor> subgrupo) {
        if (subgrupo == null) {
            this.subgrupo = new HashSet<>();
        } else {
            this.subgrupo = new HashSet<>(subgrupo);
        }
        repaint();
    }

    public void setPastores(List<Pastor> pastores) {
        if (pastores == null) {
            this.pastores = new ArrayList<>();
        } else {
            this.pastores = new ArrayList<>(pastores);
        }
        repaint();
    }

    public void setPivote(Pastor pivote) {
        this.pivote = pivote;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (pastores == null || pastores.isEmpty())
            return;

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int radius = Math.min(width, height) / 2 - 80;

        int centerX = width / 2;
        int centerY = height / 2;

        // Dibujar mesa
        g2d.setColor(new Color(210, 180, 140));
        g2d.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

        int n = pastores.size();
        double angleStep = 2 * Math.PI / n;

        Font font = g2d.getFont().deriveFont(Font.BOLD, 16f);
        g2d.setFont(font);

        for (int i = 0; i < n; i++) {
            Pastor p = pastores.get(i);
            double angle = i * angleStep - Math.PI / 2;

            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));

            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(p.getNombre());
            int textHeight = fm.getHeight();

            if (p.equals(pivote)) {
                g2d.setColor(new Color(255, 215, 0)); // dorado pivote
            } else if (subgrupo.contains(p)) {
                g2d.setColor(new Color(135, 206, 250)); // azul claro subgrupo
            } else {
                g2d.setColor(Color.WHITE);
            }

            g2d.fillOval(x - 40, y - 20, 80, 40);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(x - 40, y - 20, 80, 40);
            g2d.drawString(p.getNombre(), x - textWidth / 2, y + textHeight / 4);
        }
    }
}