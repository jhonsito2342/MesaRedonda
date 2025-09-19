/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udistrital.model;

/**
 *
 * @author Jhon
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class PilaEliminado {

    private Stack<Pastor> pila;

    public PilaEliminado() {
        pila = new Stack<>();
    }

    public void push(Pastor p) {
        pila.push(p);
    }

    public Pastor pop() {
        return pila.isEmpty() ? null : pila.pop();
    }

    public Pastor peek() {
        return pila.isEmpty() ? null : pila.peek();
    }

    public boolean isEmpty() {
        return pila.isEmpty();
    }

    public int size() {
        return pila.size();
    }

    public void mostrar() {
        if (pila.isEmpty()) {
            System.out.println("Pila vacía");
            return;
        }
        for (Pastor p : pila) {
            System.out.println(p);
        }
    }

    public List<Pastor> listar() {
        List<Pastor> lista = new ArrayList<>(pila); // de fondo -> tope
        Collections.reverse(lista); // ahora tope -> fondo
        return lista;
    }

    @Override
    public String toString() {
        return pila.toString();
    }
}
