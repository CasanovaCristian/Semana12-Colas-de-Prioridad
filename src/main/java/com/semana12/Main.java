package com.semana12;// Archivo: Main.java

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SalaUrgencias sala = new SalaUrgencias();
        boolean salir = false;

        System.out.println("=== SISTEMA DE TRIAGE DE URGENCIAS ===");

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    registrarPaciente(sc, sala);
                    break;
                case 2:
                    verSiguiente(sala);
                    break;
                case 3:
                    atenderSiguiente(sala);
                    break;
                case 4:
                    sala.mostrarContadores();
                    break;
                case 5:
                    deshacerAtencion(sala);
                    break;
                case 6:
                    sala.generarReporte();
                    break;
                case 7:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Ver quién sigue");
        System.out.println("3. Atender siguiente paciente");
        System.out.println("4. Mostrar contadores");
        System.out.println("5. Deshacer última atención (Extra)");
        System.out.println("6. Generar reporte (Extra)");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion(Scanner sc) {
        try {
            int opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer
            return opcion;
        } catch (InputMismatchException e) {
            sc.nextLine(); // Limpiar el buffer
            return -1; // Opción inválida
        }
    }

    private static void registrarPaciente(Scanner sc, SalaUrgencias sala) {
        try {
            System.out.print("Ingrese nombre del paciente: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese prioridad (1=Rojo, 2=Amarillo, 3=Verde): ");
            int numPrioridad = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            Prioridad p = Prioridad.fromInt(numPrioridad); // Convierte 1,2,3 a Enum
            sala.registrar(nombre, p);

        } catch (InputMismatchException e) {
            System.out.println("Error: Prioridad debe ser un número (1, 2 o 3).");
            sc.nextLine(); // Limpiar buffer
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + ". Use 1, 2 o 3.");
        }
    }

    private static void verSiguiente(SalaUrgencias sala) {
        Paciente siguiente = sala.verSiguiente();
        if (siguiente != null) {
            System.out.println("\n>> SIGUIENTE PACIENTE A ATENDER:");
            System.out.println(siguiente);
        } else {
            System.out.println("\n>> SALA VACÍA: No hay pacientes en espera.");
        }
    }

    private static void atenderSiguiente(SalaUrgencias sala) {
        Paciente atendido = sala.atenderSiguiente();
        if (atendido != null) {
            System.out.println("\n<< ATENDIENDO A:");
            System.out.println(atendido);
        } else {
            System.out.println("\n<< SALA VACÍA: No hay pacientes para atender.");
        }
    }

    private static void deshacerAtencion(SalaUrgencias sala) {
        Paciente reinsertado = sala.deshacerUltimaAtencion();
        if (reinsertado != null) {
            System.out.println("\n!! ACCIÓN DESHECHA. Paciente reinsertado al inicio de su cola:");
            System.out.println(reinsertado);
        } else {
            System.out.println("\n!! No hay atenciones en el historial para deshacer.");
        }
    }
}