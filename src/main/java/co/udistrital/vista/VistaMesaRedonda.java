package co.udistrital.vista;

import co.udistrital.model.*;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Jhon
 */

public class VistaMesaRedonda extends JFrame {

    public PanelMesaRedonda panelMesaRedonda;
    public JButton btnSeleccionHorario, btnSeleccionAntihorario;
    public JTextArea txtSubgrupoPivote;
    public DefaultListModel<String> modeloListaEliminados;
    public JList<String> listaEliminados;
    public JPanel panelIzquierdo;
    public JPanel panelDerecho;
    public JButton btnEliminar;
    public JPanel panelBotonesSubgrupo;
    public JComboBox<String> comboCriterioPivote;

    public VistaMesaRedonda() {
        setTitle("Mesa Redonda de Pastores");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLayout(new BorderLayout());

        txtSubgrupoPivote = new JTextArea(15, 25);
        txtSubgrupoPivote.setEditable(false);
        txtSubgrupoPivote.setBorder(BorderFactory.createTitledBorder("Información del Subgrupo y Pivote"));

        panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BorderLayout());
        panelIzquierdo.setPreferredSize(new Dimension(200, getHeight()));
        modeloListaEliminados = new DefaultListModel<>();
        listaEliminados = new JList<>(modeloListaEliminados);
        panelIzquierdo.add(new JLabel("Pila de Eliminados:"), BorderLayout.NORTH);
        panelIzquierdo.add(new JScrollPane(listaEliminados), BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        panelMesaRedonda = new PanelMesaRedonda();
        panelMesaRedonda.setPreferredSize(new Dimension(600, 600));
        panelMesaRedonda.revalidate();
        panelMesaRedonda.repaint();
        add(panelMesaRedonda, BorderLayout.CENTER);

        panelDerecho = new JPanel();
        panelDerecho.setLayout(new BoxLayout(panelDerecho, BoxLayout.Y_AXIS));
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnSeleccionHorario = new JButton("Seleccionar Subgrupo Horario");
        btnSeleccionAntihorario = new JButton("Seleccionar Subgrupo Antihorario");
        btnEliminar = new JButton("Eliminar Pastor Seleccionado");
        btnEliminar.setEnabled(false);

        panelBotonesSubgrupo = new JPanel();
        panelBotonesSubgrupo.setLayout(new BoxLayout(panelBotonesSubgrupo, BoxLayout.Y_AXIS));
        panelBotonesSubgrupo.setBorder(BorderFactory.createTitledBorder("Elige pastor a eliminar"));

        comboCriterioPivote = new JComboBox<>(new String[]{"Mayor dinero", "Mayor seguidores"});
        comboCriterioPivote.setVisible(false);

        panelDerecho.add(btnSeleccionHorario);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(btnSeleccionAntihorario);
        panelDerecho.add(Box.createVerticalStrut(20));
        panelDerecho.add(new JScrollPane(txtSubgrupoPivote));
        panelDerecho.add(Box.createVerticalStrut(20));
        panelDerecho.add(panelBotonesSubgrupo);
        panelDerecho.add(Box.createVerticalStrut(20));
        panelDerecho.add(comboCriterioPivote);
        panelDerecho.add(Box.createVerticalStrut(20));
        panelDerecho.add(btnEliminar);

        add(panelDerecho, BorderLayout.EAST);

        // Forzar scroll al fondo al iniciar
        scrollToBottomEliminados();
    }

    public void scrollToBottomEliminados() {
        SwingUtilities.invokeLater(() -> {
            if (modeloListaEliminados.getSize() > 0) {
                listaEliminados.ensureIndexIsVisible(modeloListaEliminados.getSize() - 1);
                JScrollBar vertical = ((JScrollPane) listaEliminados.getParent().getParent()).getVerticalScrollBar();
                vertical.setValue(vertical.getMaximum());
            }
        });
    }
}