/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.udistrital.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jhon
 */
public class Mesa {

    private class Nodo {

        Pastor pastor;
        Nodo siguiente;
        Nodo anterior;

        public Nodo(Pastor pastor) {
            this.pastor = pastor;
        }
    }

    private Nodo cabeza;
    private int tamano;

    public Mesa() {
        cabeza = null;
        tamano = 0;
    }

    public void agregarPastor(Pastor p) {
        Nodo nuevo = new Nodo(p);
        if (cabeza == null) {
            cabeza = nuevo;
            cabeza.siguiente = cabeza;
            cabeza.anterior = cabeza;
        } else {
            Nodo ultimo = cabeza.anterior;
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
        }
        tamano++;
    }

    public void eliminarPastor(Pastor p) {
        if (cabeza == null) {
            return;
        }

        Nodo actual = cabeza;
        do {
            if (actual.pastor.equals(p)) {
                if (actual == cabeza && tamano == 1) {
                    cabeza = null;
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                    if (actual == cabeza) {
                        cabeza = actual.siguiente;
                    }
                }
                tamano--;
                return;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);
    }

    public Pastor obtenerSiguiente(Pastor p) {
        if (cabeza == null) {
            return null;
        }

        Nodo actual = cabeza;
        do {
            if (actual.pastor.equals(p)) {
                return actual.siguiente.pastor;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);
        return null;
    }

    public Pastor obtenerAnterior(Pastor p) {
        if (cabeza == null) return null;
        Nodo actual = cabeza;
        do {
            if (actual.pastor.equals(p)) {
                return actual.anterior.pastor;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);
        return null;
    }


    public void mostrar() {
        if (cabeza == null) {
            System.out.println("Mesa vacía");
            return;
        }

        Nodo actual = cabeza;
        do {
            System.out.println(actual.pastor.getNombre());
            actual = actual.siguiente;
        } while (actual != cabeza);
    }

    public List<Pastor> listarPastores() {
        List<Pastor> lista = new ArrayList<>();
        if (cabeza == null) {
            return lista;
        }

        Nodo actual = cabeza;
        do {
            lista.add(actual.pastor);
            actual = actual.siguiente;
        } while (actual != cabeza);

        return lista;
    }

    public int getSize() {
        return tamano;
    }

    public Pastor getCabeza() {
        return (cabeza != null) ? cabeza.pastor : null;
    }
}
