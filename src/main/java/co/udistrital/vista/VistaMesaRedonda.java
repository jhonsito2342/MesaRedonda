package co.udistrital.vista;

import co.udistrital.model.Pastor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;  // Import correcto para List genérico
import java.util.ArrayList; // si se usa explícitamente

public class VistaMesaRedonda extends JFrame {

    public PanelMesaRedonda panelMesaRedonda;
    public JButton btnSeleccionHorario, btnSeleccionAntihorario;
    public JTextArea txtSubgrupoPivote;
    private JPanel panelListaEliminados;
    private JScrollPane scrollPaneEliminados;

    public JPanel panelIzquierdo;
    public JPanel panelDerecho;
    public JButton btnEliminar;
    public JButton btnSalvarPastor;
    public JComboBox<String> comboCriterioPivote;
    public JComboBox<String> comboCriterioEliminar;

    public JTextArea txtRegistroMovimientos;

    public VistaMesaRedonda() {
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        panelIzquierdo = new JPanel(new BorderLayout(10, 10));
        panelIzquierdo.setPreferredSize(new Dimension(320, 0));
        panelIzquierdo.setBorder(BorderFactory.createTitledBorder("Eliminados y Registro"));

        panelListaEliminados = new JPanel();
        panelListaEliminados.setLayout(new BoxLayout(panelListaEliminados, BoxLayout.Y_AXIS));

        scrollPaneEliminados = new JScrollPane(panelListaEliminados);
        scrollPaneEliminados.setPreferredSize(new Dimension(300, 300));

        JPanel panelPilaConEtiqueta = new JPanel(new BorderLayout());
        panelPilaConEtiqueta.setBorder(BorderFactory.createTitledBorder("Pila de Eliminados"));
        panelPilaConEtiqueta.add(scrollPaneEliminados, BorderLayout.CENTER);

        txtRegistroMovimientos = new JTextArea();
        txtRegistroMovimientos.setEditable(false);
        txtRegistroMovimientos.setLineWrap(true);
        txtRegistroMovimientos.setWrapStyleWord(true);

        JScrollPane scrollRegistro = new JScrollPane(txtRegistroMovimientos);
        scrollRegistro.setPreferredSize(new Dimension(300, 250));
        scrollRegistro.setBorder(BorderFactory.createTitledBorder("Registro de Movimientos"));

        panelIzquierdo.add(panelPilaConEtiqueta, BorderLayout.NORTH);
        panelIzquierdo.add(scrollRegistro, BorderLayout.CENTER);

        add(panelIzquierdo, BorderLayout.WEST);

        panelMesaRedonda = new PanelMesaRedonda();
        panelMesaRedonda.setBorder(BorderFactory.createTitledBorder("Mesa Redonda"));
        add(panelMesaRedonda, BorderLayout.CENTER);

        panelDerecho = new JPanel();
        panelDerecho.setPreferredSize(new Dimension(320, 0));
        panelDerecho.setLayout(new BoxLayout(panelDerecho, BoxLayout.Y_AXIS));
        panelDerecho.setBorder(BorderFactory.createTitledBorder("Controles"));

        btnSeleccionHorario = new JButton("Seleccionar Subgrupo Horario");
        btnSeleccionAntihorario = new JButton("Seleccionar Subgrupo Antihorario");

        btnEliminar = new JButton("Eliminar Pastor Seleccionado");
        btnEliminar.setEnabled(false);

        btnSalvarPastor = new JButton("Salvar Pastor de la Pila");
        btnSalvarPastor.setEnabled(false);

        comboCriterioEliminar = new JComboBox<>(new String[]{
            "Mayor dinero", "Menor dinero", "Mayor seguidores", "Menor seguidores"
        });
        comboCriterioEliminar.setBorder(BorderFactory.createTitledBorder("Criterio para eliminar"));
        comboCriterioEliminar.setAlignmentX(Component.CENTER_ALIGNMENT);

        comboCriterioPivote = new JComboBox<>(new String[]{
            "Mayor dinero", "Menor dinero", "Mayor seguidores", "Menor seguidores"
        });
        comboCriterioPivote.setBorder(BorderFactory.createTitledBorder("Criterio para pivote"));
        comboCriterioPivote.setVisible(false);
        comboCriterioPivote.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtSubgrupoPivote = new JTextArea(10, 25);
        txtSubgrupoPivote.setEditable(false);
        txtSubgrupoPivote.setLineWrap(true);
        txtSubgrupoPivote.setWrapStyleWord(true);
        txtSubgrupoPivote.setBorder(BorderFactory.createTitledBorder("Información Subgrupo y Pivote"));

        JScrollPane scrollSubgrupo = new JScrollPane(txtSubgrupoPivote);
        scrollSubgrupo.setPreferredSize(new Dimension(300, 130));

        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(btnSeleccionHorario);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(btnSeleccionAntihorario);
        panelDerecho.add(Box.createVerticalStrut(15));
        panelDerecho.add(scrollSubgrupo);
        panelDerecho.add(Box.createVerticalStrut(15));
        panelDerecho.add(comboCriterioEliminar);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(btnEliminar);
        panelDerecho.add(Box.createVerticalStrut(20));
        panelDerecho.add(comboCriterioPivote);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(btnSalvarPastor);
        panelDerecho.add(Box.createVerticalGlue());

        add(panelDerecho, BorderLayout.EAST);
    }

    public void agregarEliminado(String nombre, Runnable onClick) {
        JLabel label = new JLabel(nombre);
        label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onClick.run();
            }
        });
        panelListaEliminados.add(label, 0);
        panelListaEliminados.revalidate();
        panelListaEliminados.repaint();

        JScrollBar vertical = scrollPaneEliminados.getVerticalScrollBar();
        SwingUtilities.invokeLater(() -> vertical.setValue(vertical.getMaximum()));
    }

    public void limpiarEliminados() {
        panelListaEliminados.removeAll();
        panelListaEliminados.revalidate();
        panelListaEliminados.repaint();
    }

    public void agregarRegistroMovimiento(String texto) {
        if (txtRegistroMovimientos != null) {
            txtRegistroMovimientos.append(texto + "\n");
            SwingUtilities.invokeLater(() -> txtRegistroMovimientos.setCaretPosition(txtRegistroMovimientos.getDocument().getLength()));
        }
    }

    public void actualizarMesa(java.util.List<Pastor> pastores, Pastor pivote, java.util.List<Pastor> subgrupo) {
        panelMesaRedonda.setPastores(pastores);
        panelMesaRedonda.setPivote(pivote);
        panelMesaRedonda.setSubgrupo(subgrupo);
        panelMesaRedonda.repaint();
    }
}
