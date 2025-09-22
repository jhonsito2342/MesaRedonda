package co.udistrital.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import co.udistrital.model.Pastor;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

public class VistaTablaPastores extends JFrame {

    private JTable tablaPastores;
    private DefaultTableModel modeloTabla;
    public JButton continuarButton;

    public VistaTablaPastores() {
        setTitle("Listado de Pastores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500); // Aumenté ligeramente el tamaño para mejor visualización
        setLocationRelativeTo(null);
        
        // Establecer icono de la ventana
        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/icon.png")));
        } catch (Exception e) {
            // Si no hay icono, continuar sin él
        }

        // Configurar el fondo principal
        getContentPane().setBackground(new Color(245, 245, 245));
        
        // Crear panel principal con bordes y sombra visual
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(245, 245, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        modeloTabla = new DefaultTableModel(new String[]{"Nombre", "Religión", "Monedas", "Seguidores"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaPastores = new JTable(modeloTabla) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                
                // Color de fondo alternado para filas
                if (isRowSelected(row)) {
                    c.setBackground(new Color(220, 240, 255)); // Azul claro para selección
                    c.setForeground(Color.BLACK);
                } else {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(248, 248, 248));
                    }
                    c.setForeground(Color.BLACK);
                }
                
                // Centrar contenido de las columnas
                if (c instanceof JLabel) {
                    ((JLabel) c).setHorizontalAlignment(JLabel.CENTER);
                }
                
                return c;
            }
        };

        // Personalizar la apariencia de la tabla
        tablaPastores.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaPastores.setRowHeight(30);
        tablaPastores.setSelectionBackground(new Color(180, 220, 255));
        tablaPastores.setSelectionForeground(Color.BLACK);
        tablaPastores.setGridColor(new Color(220, 220, 220));
        tablaPastores.setShowGrid(true);
        tablaPastores.setIntercellSpacing(new Dimension(1, 1));
        
        // Personalizar el header de la tabla
        JTableHeader header = tablaPastores.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(70, 130, 180)); // Azul acero
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        // Centrar contenido de las columnas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tablaPastores.getColumnCount(); i++) {
            tablaPastores.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Personalizar el scroll pane
        JScrollPane scrollPane = new JScrollPane(tablaPastores);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        // Crear título decorativo
        JLabel tituloLabel = new JLabel("LISTADO DE PASTORES", JLabel.CENTER);
        tituloLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(70, 130, 180));
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Personalizar el botón
        continuarButton = new JButton("Continuar a Mesa Redonda");
        continuarButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        continuarButton.setBackground(new Color(70, 130, 180));
        continuarButton.setForeground(Color.WHITE);
        continuarButton.setFocusPainted(false);
        continuarButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 110, 160), 2),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        continuarButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efecto hover para el botón
        continuarButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                continuarButton.setBackground(new Color(90, 150, 200));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                continuarButton.setBackground(new Color(70, 130, 180));
            }
        });

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(new Color(245, 245, 245));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        panelBoton.add(continuarButton);

        // Ensamblar la interfaz
        mainPanel.add(tituloLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(panelBoton, BorderLayout.SOUTH);
        
        add(mainPanel);
    }

    public void mostrarPastores(List<Pastor> pastores) {
        modeloTabla.setRowCount(0);
        for (Pastor p : pastores) {
            modeloTabla.addRow(new Object[]{
                    p.getNombre(),
                    p.getReligion(),
                    String.format("%.2f", p.getMonedas()),
                    p.getSeguidores()
            });
        }
        
        // Ajustar automáticamente el ancho de las columnas después de cargar datos
        for (int column = 0; column < tablaPastores.getColumnCount(); column++) {
            TableColumn tableColumn = tablaPastores.getColumnModel().getColumn(column);
            int preferredWidth = tableColumn.getMinWidth();
            int maxWidth = tableColumn.getMaxWidth();
            
            for (int row = 0; row < tablaPastores.getRowCount(); row++) {
                TableCellRenderer cellRenderer = tablaPastores.getCellRenderer(row, column);
                Component c = tablaPastores.prepareRenderer(cellRenderer, row, column);
                int width = c.getPreferredSize().width + tablaPastores.getIntercellSpacing().width;
                if (width > preferredWidth) {
                    preferredWidth = width;
                }
            }
            
            if (preferredWidth > maxWidth) {
                preferredWidth = maxWidth;
            }
            
            tableColumn.setPreferredWidth(preferredWidth + 10); // Pequeño margen
        }
    }
}