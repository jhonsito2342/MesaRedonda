package co.udistrital.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import co.udistrital.model.Pastor;

public class VistaTablaPastores extends JFrame {

    private JTable tablaPastores;
    private DefaultTableModel modeloTabla;
    public JButton continuarButton;

    public VistaTablaPastores() {
        setTitle("Listado de Pastores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);

        modeloTabla = new DefaultTableModel(new String[]{"Nombre", "Religión", "Monedas", "Seguidores"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPastores = new JTable(modeloTabla);
        add(new JScrollPane(tablaPastores), BorderLayout.CENTER);

        continuarButton = new JButton("Continuar a Mesa Redonda");
        JPanel panelBoton = new JPanel();
        panelBoton.add(continuarButton);
        add(panelBoton, BorderLayout.SOUTH);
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
    }
}