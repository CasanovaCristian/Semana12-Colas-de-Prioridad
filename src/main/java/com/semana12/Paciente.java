package com.semana12;// Archivo: Paciente.java

import java.text.SimpleDateFormat;
import java.util.Date;

public class Paciente {
    // Formateador para mostrar la hora legible para la prioridad
    private static final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
    private String nombre;
    private Prioridad prioridad;
    private long horaLlegadaTimestamp; // Se guarda como un número (timestamp)

    public Paciente(String nombre, Prioridad prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.horaLlegadaTimestamp = System.currentTimeMillis(); // Se registra al crear
    }

    public String getNombre() {
        return nombre;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    /**
     * Devuelve la hora de llegada como un texto formateado.
     */
    public String getHoraLlegadaFormateada() {
        return sdf.format(new Date(this.horaLlegadaTimestamp));
    }

    @Override
    public String toString() {
        // Este es el formato que se usará en los reportes
        return String.format("  - %-20s (Prioridad: %-8s | Llegada: %s)",
                this.nombre,
                this.prioridad,
                getHoraLlegadaFormateada());
    }
}