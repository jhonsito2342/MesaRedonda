/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.udistrital.control;

import co.udistrital.model.*;
import co.udistrital.vista.*;
import co.udistrital.control.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

/**
 *
 * @author Jhon
 */

public class ControlJuego implements ActionListener {

    private Juego juego;
    private VistaPastores vistaPastores;
    private VistaTablaPastores vistaTabla;
    public VistaMesaRedonda vistaMesa;
    private List<Pastor> subgrupoActual = new ArrayList<>();
    private Pastor pastorSeleccionado = null;
    private boolean subgrupoSeleccionado = false;
    private int rondaActual = 1;

    public ControlJuego() {
        juego = new Juego();

        vistaPastores = new VistaPastores();
        vistaTabla = new VistaTablaPastores();
        vistaMesa = new VistaMesaRedonda();

        vistaMesa.btnEliminar.addActionListener(e -> {
            if (pastorSeleccionado != null) {
                eliminarPastor(pastorSeleccionado);
            }
        });

        vistaPastores.enviarButton.addActionListener(this);
        vistaPastores.jButtonAutom.addActionListener(this);

        vistaTabla.continuarButton.addActionListener(this);

        vistaMesa.btnSeleccionHorario.addActionListener(e -> seleccionarSubgrupoDireccion("horario"));
        vistaMesa.btnSeleccionAntihorario.addActionListener(e -> seleccionarSubgrupoDireccion("antihorario"));

        vistaMesa.comboCriterioPivote.addActionListener(e -> {
            if (rondaActual > 1) {
                String criterio = (String) vistaMesa.comboCriterioPivote.getSelectedItem();
                elegirPivoteSegunCriterio(criterio);
                actualizarMesaYPivote();
            }
        });

        // Mostrar la vista de registro primero
        vistaPastores.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vistaPastores.enviarButton) {
            String nombre = vistaPastores.jTextAreaNombre.getText().trim();
            String religion = (String) vistaPastores.jComboReligion.getSelectedItem();
            String monedasStr = vistaPastores.jTextAreaMonedas.getText().trim();
            String seguidoresStr = vistaPastores.jTextAreaSeguidores.getText().trim();

            if (nombre.isEmpty() || monedasStr.isEmpty() || seguidoresStr.isEmpty()) {
                vistaPastores.mostrarMensajeCreacion("Por favor, complete todos los campos.");
                return;
            }

            try {
                double monedas = Double.parseDouble(monedasStr);
                int seguidores = Integer.parseInt(seguidoresStr);

                juego.agregarPastor(new Pastor(nombre, religion, monedas, seguidores));
                vistaPastores.mostrarMensajeCreacion("Pastor registrado correctamente.");
                vistaPastores.jTextAreaNombre.setText("");
                vistaPastores.jTextAreaMonedas.setText("");
                vistaPastores.jTextAreaSeguidores.setText("");
            } catch (NumberFormatException ex) {
                vistaPastores.mostrarMensajeCreacion("Ingrese valores numéricos válidos en monedas y seguidores.");
            }

        } else if (src == vistaPastores.jButtonAutom) {
            crearPastoresAutom();
            vistaPastores.setVisible(false);

            List<Pastor> pastores = juego.getMesa().listarPastores();
            vistaTabla.mostrarPastores(pastores);
            vistaTabla.setVisible(true);

        } else if (src == vistaTabla.continuarButton) {
            vistaTabla.setVisible(false);

            juego.escogerPivote();
            juego.fijarOrdenAleatorio();

            siguienteRonda();
            vistaMesa.setVisible(true);
        }
    }

    private void seleccionarSubgrupoDireccion(String direccion) {
        if (subgrupoSeleccionado) return;
        subgrupoSeleccionado = true;

        int cantidad = 1 + (int) (Math.random() * (juego.getOrdenActual().size() - 1));
        subgrupoActual = juego.formarSubgrupoDireccion(direccion, cantidad);
        vistaMesa.panelMesaRedonda.setSubgrupo(subgrupoActual);

        Pastor pivote = juego.getPivoteActual();

        StringBuilder sb = new StringBuilder();
        sb.append("Pivote:\n").append(formatearPastor(pivote)).append("\n\n");
        sb.append("Subgrupo (" + subgrupoActual.size() + " pastores):\n");
        for (Pastor p : subgrupoActual) {
            sb.append(formatearPastor(p)).append("\n");
        }
        vistaMesa.txtSubgrupoPivote.setText(sb.toString());

        vistaMesa.btnSeleccionHorario.setEnabled(false);
        vistaMesa.btnSeleccionAntihorario.setEnabled(false);

        actualizarBotonesSubgrupo();
    }

    private void actualizarBotonesSubgrupo() {
        vistaMesa.panelBotonesSubgrupo.removeAll();

        ButtonGroup grupoBotones = new ButtonGroup();

        for (Pastor p : subgrupoActual) {
            JToggleButton btn = new JToggleButton(p.getNombre());
            btn.addActionListener(e -> {
                pastorSeleccionado = p;
                vistaMesa.btnEliminar.setEnabled(true);
            });
            grupoBotones.add(btn);
            vistaMesa.panelBotonesSubgrupo.add(btn);
        }

        if (!subgrupoActual.isEmpty()) {
            ((JToggleButton) vistaMesa.panelBotonesSubgrupo.getComponent(0)).setSelected(true);
            pastorSeleccionado = subgrupoActual.get(0);
            vistaMesa.btnEliminar.setEnabled(true);
        } else {
            pastorSeleccionado = null;
            vistaMesa.btnEliminar.setEnabled(false);
        }

        vistaMesa.panelBotonesSubgrupo.revalidate();
        vistaMesa.panelBotonesSubgrupo.repaint();
    }

    private void eliminarPastor(Pastor p) {
        if (!subgrupoActual.contains(p)) return;

        juego.getMesa().eliminarPastor(p);
        juego.getPila().push(p);
        subgrupoActual.remove(p);

        juego.fijarOrdenAleatorio();

        vistaMesa.modeloListaEliminados.addElement(p.getNombre());
        vistaMesa.scrollToBottomEliminados();

        actualizarMesaYPivote();

        actualizarVistaSubgrupo();

        rondaActual++;

        siguienteRonda();
    }


    private void siguienteRonda() {
        if (juego.getMesa().getSize() <= 1) {
            Pastor ganador = juego.getMesa().getCabeza();
            String mensaje = ganador != null ?
                    "¡Juego terminado! El ganador es: " + ganador.getNombre() :
                    "¡Juego terminado! No quedan pastores.";
            JOptionPane.showMessageDialog(vistaMesa, mensaje);

            vistaMesa.btnSeleccionHorario.setEnabled(false);
            vistaMesa.btnSeleccionAntihorario.setEnabled(false);
            vistaMesa.btnEliminar.setEnabled(false);
            vistaMesa.panelBotonesSubgrupo.removeAll();
            vistaMesa.panelBotonesSubgrupo.revalidate();
            vistaMesa.panelBotonesSubgrupo.repaint();
            vistaMesa.comboCriterioPivote.setVisible(false);

            return;
        }

        if (rondaActual == 1) {
            Pastor pivoteMaxDinero = juego.getMesa().listarPastores().stream()
                    .max(Comparator.comparingDouble(Pastor::getMonedas))
                    .orElse(null);
            juego.setPivoteActual(pivoteMaxDinero);

            vistaMesa.comboCriterioPivote.setVisible(false);
        } else {
            vistaMesa.comboCriterioPivote.setVisible(true);
        }

        actualizarMesaYPivote();

        subgrupoSeleccionado = false;
        vistaMesa.btnSeleccionHorario.setEnabled(true);
        vistaMesa.btnSeleccionAntihorario.setEnabled(true);

        vistaMesa.txtSubgrupoPivote.setText("");
        vistaMesa.panelBotonesSubgrupo.removeAll();
        vistaMesa.btnEliminar.setEnabled(false);

        vistaMesa.panelMesaRedonda.repaint();
    }

    private void elegirPivoteSegunCriterio(String criterio) {
        Pastor pivoteElegido = null;
        if ("Mayor dinero".equals(criterio)) {
            pivoteElegido = juego.getMesa().listarPastores().stream()
                    .max(Comparator.comparingDouble(Pastor::getMonedas))
                    .orElse(null);
        } else if ("Mayor seguidores".equals(criterio)) {
            pivoteElegido = juego.getMesa().listarPastores().stream()
                    .max(Comparator.comparingInt(Pastor::getSeguidores))
                    .orElse(null);
        }
        juego.setPivoteActual(pivoteElegido);
    }

    private void actualizarMesaYPivote() {
        List<Pastor> orden = juego.getOrdenActual();
        vistaMesa.panelMesaRedonda.setPastores(orden);
        vistaMesa.panelMesaRedonda.setPivote(juego.getPivoteActual());
        vistaMesa.panelMesaRedonda.repaint();
    }

    private void actualizarVistaSubgrupo() {
        vistaMesa.panelMesaRedonda.setSubgrupo(subgrupoActual);

        Pastor pivote = juego.getPivoteActual();
        StringBuilder sb = new StringBuilder();
        sb.append("Pivote:\n").append(formatearPastor(pivote)).append("\n\n");
        sb.append("Subgrupo (" + subgrupoActual.size() + " pastores):\n");
        for (Pastor p : subgrupoActual) {
            sb.append(formatearPastor(p)).append("\n");
        }
        vistaMesa.txtSubgrupoPivote.setText(sb.toString());

        if (subgrupoActual.isEmpty()) {
            vistaMesa.btnSeleccionHorario.setEnabled(true);
            vistaMesa.btnSeleccionAntihorario.setEnabled(true);
        }
    }

    private String formatearPastor(Pastor p) {
        return String.format("Nombre: %s | Religión: %s | Monedas: %.2f | Seguidores: %d",
                p.getNombre(), p.getReligion(), p.getMonedas(), p.getSeguidores());
    }

    public void crearPastoresAutom() {
        String[] nombres = {"Andres", "Luis", "Marta", "Sofia", "Juan", "Ana", "Diego", "Lina", "Pablo", "Sara"};
        String[] religiones = {"Cristiano", "Ateo", "Satanico", "Musulmán"};

        juego = new Juego();

        for (String nombre : nombres) {
            String religion = religiones[(int) (Math.random() * religiones.length)];
            double monedas = 500 + Math.random() * 1600;
            int seguidores = 100 + (int) (Math.random() * 900);

            juego.agregarPastor(new Pastor(nombre, religion, monedas, seguidores));
        }

        juego.escogerPivote();
        juego.fijarOrdenAleatorio();
    }
}