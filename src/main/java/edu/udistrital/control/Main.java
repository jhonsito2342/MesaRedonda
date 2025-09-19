/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package edu.udistrital.control;

import edu.udistrital.model.Juego;
import edu.udistrital.model.Pastor;
import java.util.Scanner;

/**
 *
 * @author Jhon
 */
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Juego juego = new Juego();
        Scanner sc = new Scanner(System.in);

        crearAutPastores(juego);

        System.out.println("=== MESA REDONDA DE PASTORES ===");

        Set<String> criteriosValidos = new HashSet<>(Arrays.asList(
                "mayorMonedas", "menorMonedas", "mayorSeguidores", "menorSeguidores"
        ));

        while (juego.getMesa().getSize() > 1) {
            // Mostrar mesa
            System.out.println("\nPastores en mesa:");
            for (Pastor p : juego.getMesa().listarPastores()) {
                System.out.println(" - " + p.getNombre() + " (" + p.getReligion()
                        + ", monedas: " + p.getMonedas()
                        + ", seguidores: " + p.getSeguidores() + ")");
            }

            // 1) Pedir criterio (validad)
            String criterio;
            while (true) {
                System.out.println("\nElige criterio (mayorMonedas, menorMonedas, mayorSeguidores, menorSeguidores)");
                System.out.println("o escribe 'Salir' para terminar el juego.");
                criterio = sc.nextLine().trim();
                if (criterio.equalsIgnoreCase("Salir")) {
                    System.out.println("Saliendo del juego...");
                    sc.close();
                    return;
                }
                if (criteriosValidos.contains(criterio)) {
                    break;
                }
                System.out.println("Criterio no válido. Intenta de nuevo.");
            }

            // 2) Escoger pivote según criterio
            juego.escogerPivote(criterio);
            Pastor pivote = juego.getPivoteActual();
            if (pivote == null) {
                System.out.println("No se pudo seleccionar pivote. Continuando...");
                continue;
            }
            System.out.println("Pivote seleccionado: " + pivote.getNombre() + " (" + pivote.getReligion() + ")");

            // 3) Pedir acción: Eliminar o Salvar
            String accion;
            while (true) {
                System.out.println("Acción a realizar: 'Eliminar' o 'Salvar' (o 'Salir'):");
                accion = sc.nextLine().trim();
                if (accion.equalsIgnoreCase("Salir")) {
                    System.out.println("Saliendo del juego...");
                    sc.close();
                    return;
                }
                if (accion.equalsIgnoreCase("Eliminar") || accion.equalsIgnoreCase("Salvar")) {
                    break;
                }
                System.out.println("Acción no válida. Escribe 'Eliminar' o 'Salvar'.");
            }

            if (accion.equalsIgnoreCase("Salvar")) {
                // llamar salvarDePila() que debe devolver un String con el mensaje
                String mensaje = juego.salvarDePila();
                System.out.println(mensaje);
            } else { // Eliminar
                // Guardar tope antes para detectar si hubo eliminación
                Pastor topAntes = juego.getPila().peek();
                juego.eliminarPorCriterio(criterio);
                Pastor topDespues = juego.getPila().peek();

                if (topDespues != null && topDespues != topAntes) {
                    System.out.println("Eliminado: " + topDespues.getNombre() + " (" + topDespues.getReligion()
                            + "), monedas: " + topDespues.getMonedas());
                } else {
                    System.out.println("No se eliminó a nadie en esta ronda (restricción de religión o subgrupo).");
                }
            }

            // Mostrar estado de la pila
            System.out.println("Pila de eliminados (tope -> fondo):");
            for (Pastor p : juego.getPila().listar()) {
                System.out.println(" - " + p.getNombre() + " (" + p.getReligion() + ", monedas: " + p.getMonedas() + ")");
            }
        }

        System.out.println("\n=== JUEGO TERMINADO ===");
        Pastor ganador = juego.getMesa().getCabeza();
        if (ganador != null) {
            System.out.println("Ganador: " + ganador.getNombre() + " (" + ganador.getReligion()
                    + "), monedas: " + ganador.getMonedas());
        } else {
            System.out.println("No hay ganador (mesa vacía).");
        }

        sc.close();
    }

    public static void crearAutPastores(Juego juego) {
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
