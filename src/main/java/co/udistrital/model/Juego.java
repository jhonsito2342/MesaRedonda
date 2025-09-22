/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.udistrital.model;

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
    private List<Pastor> ordenActual; // orden fijo de la ronda

    public Juego() {
        mesa = new Mesa();
        pila = new PilaEliminado();
        random = new Random();
    }

    public void agregarPastor(Pastor p) {
        mesa.agregarPastor(p);
    }

    public void escogerPivote() {
        if (mesa.getSize() == 0) {
            pivoteActual = null;
            return;
        }
        Pastor maxMonedas = null;
        for (Pastor p : mesa.listarPastores()) {
            if (maxMonedas == null || p.getMonedas() > maxMonedas.getMonedas()) {
                maxMonedas = p;
            }
        }
        pivoteActual = maxMonedas;
    }

    public void fijarOrdenAleatorio() {
        ordenActual = new ArrayList<>(mesa.listarPastores());
        Collections.shuffle(ordenActual);
    }

    public List<Pastor> getOrdenActual() {
        if (ordenActual == null)
            return new ArrayList<>();
        return ordenActual;
    }

    public Pastor obtenerVecino(Pastor p, String direccion) {
        if (ordenActual == null || ordenActual.isEmpty()) return null;
        int index = ordenActual.indexOf(p);
        int n = ordenActual.size();
        if (index == -1) return null;

        if ("horario".equalsIgnoreCase(direccion)) {
            return ordenActual.get((index + 1) % n);
        } else {
            return ordenActual.get((index - 1 + n) % n);
        }
    }

    public List<Pastor> formarSubgrupoDireccion(String direccion, int cantidad) {
        List<Pastor> subgrupo = new ArrayList<>();
        if (ordenActual == null || pivoteActual == null) return subgrupo;
        int n = ordenActual.size();

        if (cantidad > n - 1) cantidad = n - 1;

        Pastor actual = pivoteActual;
        for (int i = 0; i < cantidad; i++) {
            actual = obtenerVecino(actual, direccion);
            if (actual != null) {
                subgrupo.add(actual);
            }
        }
        return subgrupo;
    }

    // 3. Eliminar a alguien del subgrupo bajo el criterio
    public String eliminarPorCriterio(String criterio, String direccion, int cantidad) {
        List<Pastor> subgrupo = formarSubgrupoDireccion(direccion, cantidad);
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

    public void setPivoteActual(Pastor pivoteActual) {
        this.pivoteActual = pivoteActual;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public PilaEliminado getPila() {
        return pila;
    }
}
