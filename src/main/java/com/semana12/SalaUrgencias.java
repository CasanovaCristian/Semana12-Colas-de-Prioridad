package com.semana12;// Archivo: SalaUrgencias.java

import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class SalaUrgencias {

    // Usamos Deque (una cola más avanzada) para poder reinsertar al inicio
    private Deque<Paciente> colaRojo;
    private Deque<Paciente> colaAmarillo;
    private Deque<Paciente> colaVerde;

    // Extra: Historial con pila para "deshacer"
    private Stack<Paciente> historialAtencion;

    public SalaUrgencias() {
        colaRojo = new LinkedList<>();
        colaAmarillo = new LinkedList<>();
        colaVerde = new LinkedList<>();
        historialAtencion = new Stack<>();
    }

    /**
     * 1. Registrar llegada de paciente
     */
    public void registrar(String nombre, Prioridad p) {
        Paciente nuevoPaciente = new Paciente(nombre, p);
        switch (p) {
            case ROJO:
                colaRojo.addLast(nuevoPaciente); // Se añade al final (FIFO)
                break;
            case AMARILLO:
                colaAmarillo.addLast(nuevoPaciente);
                break;
            case VERDE:
                colaVerde.addLast(nuevoPaciente);
                break;
        }
        System.out.println("\n>> PACIENTE REGISTRADO:");
        System.out.println(nuevoPaciente);
    }

    /**
     * 2. Ver quién sigue (peek)
     */
    public Paciente verSiguiente() {
        if (!colaRojo.isEmpty()) {
            return colaRojo.peekFirst();
        } else if (!colaAmarillo.isEmpty()) {
            return colaAmarillo.peekFirst();
        } else if (!colaVerde.isEmpty()) {
            return colaVerde.peekFirst();
        }
        return null; // No hay nadie
    }

    /**
     * 3. Atender siguiente (poll) siguiendo triage
     * Extra: Desempate por hora de llegada (implícito por FIFO)
     */
    public Paciente atenderSiguiente() {
        Paciente pacienteAtendido = null;

        if (!colaRojo.isEmpty()) {
            pacienteAtendido = colaRojo.pollFirst();
        } else if (!colaAmarillo.isEmpty()) {
            pacienteAtendido = colaAmarillo.pollFirst();
        } else if (!colaVerde.isEmpty()) {
            pacienteAtendido = colaVerde.pollFirst();
        }

        if (pacienteAtendido != null) {
            // Añadir al historial para el "deshacer"
            historialAtencion.push(pacienteAtendido);
        }
        return pacienteAtendido;
    }

    /**
     * 4. Mostrar contador por prioridad
     */
    public void mostrarContadores() {
        System.out.println("\n--- CONTADORES EN ESPERA ---");
        System.out.println(" [1] ROJO:    " + colaRojo.size());
        System.out.println(" [2] AMARILLO: " + colaAmarillo.size());
        System.out.println(" [3] VERDE:   " + colaVerde.size());
        System.out.println("----------------------------");
    }

    // --- MÉTODOS DE EXTRAS OPCIONALES ---

    /**
     * Extra: Deshacer la última atención (reinsertar)
     */
    public Paciente deshacerUltimaAtencion() {
        if (historialAtencion.isEmpty()) {
            return null; // No hay nada que deshacer
        }

        Paciente pacienteAReinsertar = historialAtencion.pop();

        // Reinsertamos al *inicio* de su cola
        switch (pacienteAReinsertar.getPrioridad()) {
            case ROJO:
                colaRojo.addFirst(pacienteAReinsertar);
                break;
            case AMARILLO:
                colaAmarillo.addFirst(pacienteAReinsertar);
                break;
            case VERDE:
                colaVerde.addFirst(pacienteAReinsertar);
                break;
        }
        return pacienteAReinsertar;
    }

    /**
     * Extra: Reporte simple: lista de atendidos y en espera
     */
    public void generarReporte() {
        System.out.println("\n==================================");
        System.out.println("     REPORTE DE SALA DE URGENCIAS");
        System.out.println("==================================");

        System.out.println("\n--- PACIENTES EN ESPERA (" +
                (colaRojo.size() + colaAmarillo.size() + colaVerde.size()) + ") ---");

        System.out.println("ROJOS (" + colaRojo.size() + "):");
        if (colaRojo.isEmpty()) System.out.println("  (Ninguno)");
        colaRojo.forEach(System.out::println);

        System.out.println("AMARILLOS (" + colaAmarillo.size() + "):");
        if (colaAmarillo.isEmpty()) System.out.println("  (Ninguno)");
        colaAmarillo.forEach(System.out::println);

        System.out.println("VERDES (" + colaVerde.size() + "):");
        if (colaVerde.isEmpty()) System.out.println("  (Ninguno)");
        colaVerde.forEach(System.out::println);

        System.out.println("\n--- PACIENTES ATENDIDOS (" + historialAtencion.size() + ") ---");
        if (historialAtencion.isEmpty()) {
            System.out.println("  (Ninguno)");
        } else {
            // Iteramos la pila en orden inverso para ver el primero que se atendió
            for (int i = 0; i < historialAtencion.size(); i++) {
                System.out.println(historialAtencion.get(i));
            }
        }
        System.out.println("==================================\n");
    }
}