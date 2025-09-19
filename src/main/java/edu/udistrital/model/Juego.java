/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udistrital.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Jhon
 */
public class Juego {

    private Mesa mesa;
    private PilaEliminado pila;
    private Pastor pivoteActual;
    private Random random;

    public Juego() {
        mesa = new Mesa();
        pila = new PilaEliminado();
        random = new Random();
    }

    public void agregarPastor(Pastor p) {
        mesa.agregarPastor(p);
    }

    // 1. Escoger pivote según criterio
    public void escogerPivote(String criterio) {
        if (mesa.getSize() == 0) {
            pivoteActual = null;
            return;
        }

        Pastor actual = mesa.getCabeza();
        Pastor mejor = actual;

        do {
            if (criterio.equals("mayorMonedas") && actual.getMonedas() > mejor.getMonedas()) {
                mejor = actual;
            } else if (criterio.equals("menorMonedas") && actual.getMonedas() < mejor.getMonedas()) {
                mejor = actual;
            } else if (criterio.equals("mayorSeguidores") && actual.getSeguidores() > mejor.getSeguidores()) {
                mejor = actual;
            } else if (criterio.equals("menorSeguidores") && actual.getSeguidores() < mejor.getSeguidores()) {
                mejor = actual;
            }
            actual = mesa.obtenerSiguiente(actual);
        } while (actual != mesa.getCabeza());

        pivoteActual = mejor;
    }

    // 2. Formar subgrupo aleatorio (todos menos el pivote)
    public List<Pastor> formarSubgrupo() {
        List<Pastor> subgrupo = new ArrayList<>();
        if (mesa.getSize() < 2 || pivoteActual == null) {
            return subgrupo;
        }

        // Total máximo de miembros que pueden entrar (n-1)
        int max = mesa.getSize() - 1;
        int cantidad = random.nextInt(max) + 1; // entre 1 y n-1

        // Recolectar todos los candidatos menos el pivote
        List<Pastor> candidatos = new ArrayList<>();
        Pastor actual = mesa.getCabeza();
        do {
            if (!actual.equals(pivoteActual)) {
                candidatos.add(actual);
            }
            actual = mesa.obtenerSiguiente(actual);
        } while (actual != mesa.getCabeza());

        // Mezclar para que sea aleatorio y tomar la cantidad
        Collections.shuffle(candidatos, random);
        for (int i = 0; i < cantidad; i++) {
            subgrupo.add(candidatos.get(i));
        }

        return subgrupo;
    }

    // 3. Eliminar a alguien del subgrupo bajo el criterio
    public String eliminarPorCriterio(String criterio) {
        List<Pastor> subgrupo = formarSubgrupo();
        if (subgrupo.isEmpty()) {
            return "Se acabo";
        }

        Pastor elegido = subgrupo.get(0);

        for (Pastor p : subgrupo) {
            if (criterio.equals("mayorMonedas") && p.getMonedas() > elegido.getMonedas()) {
                elegido = p;
            } else if (criterio.equals("menorMonedas") && p.getMonedas() < elegido.getMonedas()) {
                elegido = p;
            } else if (criterio.equals("mayorSeguidores") && p.getSeguidores() > elegido.getSeguidores()) {
                elegido = p;
            } else if (criterio.equals("menorSeguidores") && p.getSeguidores() < elegido.getSeguidores()) {
                elegido = p;
            }
        }

        // Restricción: no puede eliminar si es de su misma religión
        if (!elegido.getReligion().equals(pivoteActual.getReligion())) {
            mesa.eliminarPastor(elegido);
            pila.push(elegido);
            return "El pastor" + elegido.getNombre() + " fue eliminado y pasa a la cabeza de la pila";
        } else {
            return "El pastor" + elegido.getNombre() + "no fue eliminado por ser de la misma religion";
        }
    }

    // 4. Salvar de la pila (si misma religión, pierde la mitad de monedas)
    public String salvarDePila() {
        if (pila.isEmpty() || pivoteActual == null) {
            return "No hay pastor a quien salvar";
        }

        Pastor tope = pila.peek();
        if (tope.getReligion().equals(pivoteActual.getReligion())) {
            Pastor salvado = pila.pop();
            salvado.setMonedas(salvado.getMonedas() / 2); // pierde la mitad
            mesa.agregarPastor(salvado);
            return "El pivote " + pivoteActual.getNombre() + " salvó a " + salvado.getNombre()
                    + " (monedas ahora: " + salvado.getMonedas() + ")";
        }
        return "El pivote no pudo salvar a " + tope.getNombre() + " porque no comparte religión.";

    }

    // Getter pivote actual
    public Pastor getPivoteActual() {
        return pivoteActual;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public PilaEliminado getPila() {
        return pila;
    }
}
