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
    public VistaPastores vistaPastores;
    private VistaTablaPastores vistaTabla;
    public VistaMesaRedonda vistaMesa;
    public VistaReglas vistaReglas;
    private List<Pastor> subgrupoActual = new ArrayList<>();
    private boolean subgrupoSeleccionado = false;
    private int rondaActual = 1;

    public ControlJuego() {
        juego = new Juego();

        vistaPastores = new VistaPastores();
        vistaTabla = new VistaTablaPastores();
        vistaMesa = new VistaMesaRedonda();
        vistaReglas = new VistaReglas();
       vistaReglas.continuarButton.addActionListener(this);
        vistaMesa.btnEliminar.addActionListener(e -> {
            if (!subgrupoActual.isEmpty()) {
                String criterio = (String) vistaMesa.comboCriterioEliminar.getSelectedItem();
                Pastor paraEliminar = elegirPastorParaEliminar(criterio);
                if (paraEliminar != null) {
                    eliminarPastor(paraEliminar);
                    actualizarVistaCompleta();
                } else {
                    JOptionPane.showMessageDialog(vistaMesa, "No hay pastor para eliminar según el criterio.");
                }
            } else {
                JOptionPane.showMessageDialog(vistaMesa, "No hay subgrupo seleccionado o está vacío.");
            }
        });

        vistaMesa.btnSalvarPastor.addActionListener(e -> {
            Pastor pivote = juego.getPivoteActual();
            Pastor salvado = juego.getPila().peek();
            if (pivote != null && salvado != null && salvado.getReligion().equals(pivote.getReligion())) {
                double monedasAntes = salvado.getMonedas();
                int seguidoresAntes = salvado.getSeguidores();

                double aumentoMonedas = pivote.getMonedas() / 2;
                int aumentoSeguidores = pivote.getSeguidores() / 2;

                salvado.setMonedas(0 + aumentoMonedas);
                salvado.setSeguidores(0 + aumentoSeguidores);
                juego.getPivoteActual().setMonedas(juego.getPivoteActual().getMonedas() /2);

                vistaMesa.agregarRegistroMovimiento(String.format(
                        "El pastor %s recibe la mitad de atributos del pivote %s: +%.2f monedas, +%d seguidores.",
                        salvado.getNombre(), pivote.getNombre(), aumentoMonedas, aumentoSeguidores));
            }

            String resultado = juego.salvarDePila();
            vistaMesa.agregarRegistroMovimiento(resultado);

            if (resultado.startsWith("El pivote")) {
                juego.fijarOrdenAleatorio();
                actualizarVistaCompleta();
                rondaActual++;
                siguienteRonda();
            }
        });

        vistaPastores.enviarButton.addActionListener(this);
        vistaPastores.jButtonAutom.addActionListener(this);
        vistaTabla.continuarButton.addActionListener(this);
        vistaPastores.btnMostrarReglas.addActionListener(e -> {
            vistaPastores.setVisible(false);
            VistaReglas reglas = new VistaReglas();
            reglas.setVisible(true);
        });

        

        vistaMesa.btnSeleccionHorario.addActionListener(e -> seleccionarSubgrupoDireccion("horario"));
        vistaMesa.btnSeleccionAntihorario.addActionListener(e -> seleccionarSubgrupoDireccion("antihorario"));

        vistaMesa.comboCriterioPivote.addActionListener(e -> {
            String criterio = (String) vistaMesa.comboCriterioPivote.getSelectedItem();
            elegirPivoteSegunCriterio(criterio);
            actualizarVistaCompleta();
            vistaMesa.agregarRegistroMovimiento("Criterio de pivote cambiado a: " + criterio);
            actualizarEstadoBotonSalvar();
        });

        vistaPastores.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vistaPastores.enviarButton) {
            String nombre = vistaPastores.jTextFieldNombre.getText().trim();
            String religion = (String) vistaPastores.jComboReligion.getSelectedItem();
            String monedasStr = vistaPastores.jTextFieldMonedas.getText().trim();
            String seguidoresStr = vistaPastores.jTextFieldSeguidores.getText().trim();

            if (nombre.isEmpty() || monedasStr.isEmpty() || seguidoresStr.isEmpty()) {
                vistaPastores.mostrarMensajeCreacion("Por favor, complete todos los campos.");
                return;
            }

            try {
                double monedas = Double.parseDouble(monedasStr);
                int seguidores = Integer.parseInt(seguidoresStr);

                juego.agregarPastor(new Pastor(nombre, religion, monedas, seguidores));
                vistaPastores.mostrarMensajeCreacion("Pastor registrado correctamente.");
                vistaPastores.jTextFieldNombre.setText("");
                vistaPastores.jTextFieldMonedas.setText("");
                vistaPastores.jTextFieldSeguidores.setText("");

                vistaMesa.agregarRegistroMovimiento("Se registró pastor: " + nombre);
            } catch (NumberFormatException ex) {
                vistaPastores.mostrarMensajeCreacion("Ingrese valores numéricos válidos en monedas y seguidores.");
            }
        } else if (src == vistaPastores.jButtonAutom) {
            crearPastoresAutom();
            vistaPastores.setVisible(false);

            List<Pastor> pastores = juego.getMesa().listarPastores();
            vistaTabla.mostrarPastores(pastores);
            vistaTabla.setVisible(true);

            vistaMesa.agregarRegistroMovimiento("Se generaron pastores automáticamente.");
        } else if (src == vistaTabla.continuarButton) {
            vistaTabla.setVisible(false);
            vistaReglas.setVisible(true);
            
            juego.escogerPivote();
            juego.fijarOrdenAleatorio();

            siguienteRonda();

            vistaMesa.agregarRegistroMovimiento("Comienza la ronda " + rondaActual);
            actualizarVistaCompleta();
        }else if (src== vistaReglas.continuarButton){
            vistaReglas.setVisible(false);
            vistaMesa.setVisible(true);
        }
    }

    private Pastor elegirPastorParaEliminar(String criterio) {
        if (subgrupoActual == null || subgrupoActual.isEmpty()) {
            return null;
        }
        Pastor elegido = subgrupoActual.get(0);
        for (Pastor p : subgrupoActual) {
            switch (criterio) {
                case "Mayor dinero":
                    if (p.getMonedas() > elegido.getMonedas()) {
                        elegido = p;
                    }
                    break;
                case "Menor dinero":
                    if (p.getMonedas() < elegido.getMonedas()) {
                        elegido = p;
                    }
                    break;
                case "Mayor seguidores":
                    if (p.getSeguidores() > elegido.getSeguidores()) {
                        elegido = p;
                    }
                    break;
                case "Menor seguidores":
                    if (p.getSeguidores() < elegido.getSeguidores()) {
                        elegido = p;
                    }
                    break;
            }
        }
        return elegido;
    }

    private void seleccionarSubgrupoDireccion(String direccion) {
        if (subgrupoSeleccionado) {
            return;
        }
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
        vistaMesa.btnEliminar.setEnabled(true);

        vistaMesa.agregarRegistroMovimiento("Se seleccionó subgrupo en dirección " + direccion + " con " + subgrupoActual.size() + " pastores.");
    }

    private void eliminarPastor(Pastor p) {
        if (!subgrupoActual.contains(p)) {
            return;
        }

        Pastor pivote = juego.getPivoteActual();
        if (pivote != null) {
            double monedasAntes = pivote.getMonedas();
            int seguidoresAntes = pivote.getSeguidores();

            pivote.setMonedas(monedasAntes + p.getMonedas());
            pivote.setSeguidores(seguidoresAntes + p.getSeguidores());

            vistaMesa.agregarRegistroMovimiento(
                    String.format("El pivote %s recibe del eliminado %s: +%.2f monedas, +%d seguidores.",
                            pivote.getNombre(), p.getNombre(), p.getMonedas(), p.getSeguidores()));
        }

        juego.getMesa().eliminarPastor(p);
        juego.getPila().push(p);
        subgrupoActual.remove(p);

        juego.fijarOrdenAleatorio();

        vistaMesa.limpiarEliminados();
        List<Pastor> eliminados = juego.getPila().listar();
        Pastor cabeza = juego.getPila().peek();
        for (Pastor elim : eliminados) {
            String textoMostrar = elim.getNombre() + " (" + elim.getReligion() + ")";
            if (cabeza == elim) {
                textoMostrar += " (cima)";
            }
            final Pastor pastorParaMostrar = elim;
            vistaMesa.agregarEliminado(textoMostrar, () -> mostrarAtributosPastor(pastorParaMostrar));
        }

        actualizarVistaCompleta();

        vistaMesa.agregarRegistroMovimiento("El pastor " + p.getNombre() + " fue eliminado.");

        rondaActual++;
        siguienteRonda();
    }

    private void siguienteRonda() {
        if (juego.getMesa().getSize() <= 1) {
            Pastor ganador = juego.getMesa().getCabeza();
            String mensaje = ganador != null
                    ? "¡Juego terminado! El ganador es: " + ganador.getNombre()
                    : "¡Juego terminado! No quedan pastores.";
            JOptionPane.showMessageDialog(vistaMesa, mensaje);

            vistaMesa.agregarRegistroMovimiento("Juego terminado.");

            vistaMesa.btnSeleccionHorario.setEnabled(false);
            vistaMesa.btnSeleccionAntihorario.setEnabled(false);
            vistaMesa.btnEliminar.setEnabled(false);
            vistaMesa.btnSalvarPastor.setEnabled(false);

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

        vistaMesa.agregarRegistroMovimiento("Comienza la ronda " + rondaActual);

        subgrupoSeleccionado = false;
        vistaMesa.btnSeleccionHorario.setEnabled(true);
        vistaMesa.btnSeleccionAntihorario.setEnabled(true);
        vistaMesa.btnEliminar.setEnabled(false);

        vistaMesa.txtSubgrupoPivote.setText("");

        actualizarVistaCompleta();
    }

    private void elegirPivoteSegunCriterio(String criterio) {
        Pastor pivoteElegido = null;
        switch (criterio) {
            case "Mayor dinero":
                pivoteElegido = juego.getMesa().listarPastores().stream()
                        .max(Comparator.comparingDouble(Pastor::getMonedas))
                        .orElse(null);
                break;
            case "Menor dinero":
                pivoteElegido = juego.getMesa().listarPastores().stream()
                        .min(Comparator.comparingDouble(Pastor::getMonedas))
                        .orElse(null);
                break;
            case "Mayor seguidores":
                pivoteElegido = juego.getMesa().listarPastores().stream()
                        .max(Comparator.comparingInt(Pastor::getSeguidores))
                        .orElse(null);
                break;
            case "Menor seguidores":
                pivoteElegido = juego.getMesa().listarPastores().stream()
                        .min(Comparator.comparingInt(Pastor::getSeguidores))
                        .orElse(null);
                break;
        }
        juego.setPivoteActual(pivoteElegido);
    }

    private void actualizarVistaCompleta() {
        actualizarMesaYPivote();
        actualizarVistaSubgrupo();
        actualizarEstadoBotonSalvar();
        mostrarCabezaPilaEnAtributos();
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
    }

    private void actualizarEstadoBotonSalvar() {
        Pastor topePila = juego.getPila().peek();
        Pastor pivote = juego.getPivoteActual();

        boolean puedeSalvar = topePila != null && pivote != null
                && topePila.getReligion().equals(pivote.getReligion());

        vistaMesa.btnSalvarPastor.setEnabled(puedeSalvar);
    }

    private void mostrarCabezaPilaEnAtributos() {
        Pastor cabezaPila = juego.getPila().peek();
        if (cabezaPila != null) {
            String texto = String.format(
                    "Pastor en cabeza de la pila eliminados:\nNombre: %s\nReligión: %s\nMonedas: %.2f\nSeguidores: %d",
                    cabezaPila.getNombre(), cabezaPila.getReligion(), cabezaPila.getMonedas(), cabezaPila.getSeguidores());
            vistaMesa.txtSubgrupoPivote.setText(texto);
        } else {
            vistaMesa.txtSubgrupoPivote.setText("");
        }
    }

    private void mostrarAtributosPastor(Pastor p) {
        if (p == null) {
            vistaMesa.txtSubgrupoPivote.setText("");
            return;
        }
        String texto = String.format(
                "Nombre: %s\nReligión: %s\nMonedas: %.2f\nSeguidores: %d",
                p.getNombre(), p.getReligion(), p.getMonedas(), p.getSeguidores());
        vistaMesa.txtSubgrupoPivote.setText(texto);
    }

    private String formatearPastor(Pastor p) {
        return String.format(
                "Nombre: %s | Religión: %s | Monedas: %.2f | Seguidores: %d",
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
