package com.semana12;

// Archivo: Prioridad.java
public enum Prioridad {
    ROJO(1),
    AMARILLO(2),
    VERDE(3);

    private final int valor;

    Prioridad(int valor) {
        this.valor = valor;
    }

    /**
     * Convierte un entero (1, 2, o 3) a su respectiva Prioridad.
     */
    public static Prioridad fromInt(int p) {
        for (Prioridad pr : values()) {
            if (pr.getValor() == p) {
                return pr;
            }
        }
        // Si no es 1, 2 o 3, lanza un error que será capturado en el Main
        throw new IllegalArgumentException("Prioridad no válida: " + p);
    }

    public int getValor() {
        return valor;
    }
}