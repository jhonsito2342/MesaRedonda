/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udistrital.control;

import edu.udistrital.model.Juego;
import edu.udistrital.model.Mesa;
import edu.udistrital.model.Pastor;
import edu.udistrital.model.PilaEliminado;
import edu.udistrital.vista.VistaMesaRedonda;
import edu.udistrital.vista.VistaPastores;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Jhon
 */
public class ControlJuego implements ActionListener {

    private Juego juego;
    private VistaPastores vistaP;
    private VistaMesaRedonda vistaM;

    private Mesa mesa;
    private PilaEliminado pila;

    public ControlJuego() {
        this.juego = new Juego();
        this.vistaP = new VistaPastores();
        añadirListeners();
        vistaP.setVisible(true);
    }

    public void añadirListeners() {
        this.vistaP.enviarButton.addActionListener(this);
        this.vistaM.iniciarRonda.addActionListener(this);
        this.vistaM.actuarPivote.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == vistaP.enviarButton) {
            vistaP.mostrarMensajeCreacion("Funciona");
        } else if (src == vistaP.jButtonAutom) {
            crearAutPastores();
            vistaP.setVisible(false);
            vistaM.setVisible(true);
            if (e.getSource() == vistaM.iniciarRonda) {
                // 1. Obtener criterio desde el combo
                String criterio = (String) vistaM.jComboCriterio.getSelectedItem();

                // 2. Escoger pivote según el criterio
                juego.escogerPivote(criterio);

                Pastor pivote = juego.getPivoteActual();
                if (pivote != null) {
                    // Mostrar en combo de pivotes el actual (o actualizarlo)
                    vistaM.jComboPivote.removeAllItems();
                    vistaM.jComboPivote.addItem(pivote.getNombre());
                }
//                if(juego.getPivoteActual() != null){
//                    vistaM.jComboPivote.removeAllItems();
//                    vistaM.jComboPivote.addItem(juego.getPivoteActual().getNombre());
//                }

            }
            if (e.getSource() == vistaM.actuarPivote) {
                // 1. Capturar criterio nuevamente
                String criterio = (String) vistaM.jComboCriterio.getSelectedItem();

                if (criterio == "Eliminar") {
                    String mensaje = juego.eliminarPorCriterio(criterio);
                } else if (criterio.equals("Salvar")) {
                    String mensaje = juego.salvarDePila();
                    if (mensaje != null && !mensaje.isEmpty()) {
                        vistaM.narrador.append(mensaje + "\n");
                    } else {
                        vistaM.narrador.append("No hay pastores que salvar.\n");
                    }
                }}
        }

    }

    public void crearAutPastores() {
        juego.agregarPastor(new Pastor("Andres", "Ateo", 1200, 450));
        juego.agregarPastor(new Pastor("Luis", "Cristiano", 800, 300));
        juego.agregarPastor(new Pastor("Marta", "Musulmán", 2000, 900));
        juego.agregarPastor(new Pastor("Sofia", "Satanico", 600, 150));
        juego.agregarPastor(new Pastor("Juan", "Cristiano", 1500, 700));
        juego.agregarPastor(new Pastor("Ana", "Ateo", 950, 400));
        juego.agregarPastor(new Pastor("Diego", "Musulmán", 1800, 850));
        juego.agregarPastor(new Pastor("Lina", "Satanico", 1300, 500));
        juego.agregarPastor(new Pastor("Pablo", "Cristiano", 1700, 650));
        juego.agregarPastor(new Pastor("Sara", "Ateo", 1100, 350));

    }

}
