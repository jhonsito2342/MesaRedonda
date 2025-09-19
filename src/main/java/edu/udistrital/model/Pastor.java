/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udistrital.model;

/**
 *
 * @author Jhon
 */

public class Pastor {

    private String nombre;
    private double monedas;
    private int seguidores;
    private String religion;

    public Pastor(String nombre, String religion,double monedas,int seguidores ) {
        this.nombre = nombre;
        this.monedas = monedas;
        this.seguidores = seguidores;
        this.religion = religion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getMonedas() {
        return monedas;
    }

    public void setMonedas(double monedas) {
        this.monedas = monedas;
    }

    public int getSeguidores() {
        return seguidores;
    }

    public void setSeguidores(int seguidores) {
        this.seguidores = seguidores;
    }

    public String getReligion() {
        return religion;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    @Override
    public String toString() {
        return "Pastor{"
                + "nombre='" + nombre + '\''
                + ", monedas=" + monedas
                + ", seguidores=" + seguidores
                + ", religion='" + religion + '\''
                + '}';
    }
}
