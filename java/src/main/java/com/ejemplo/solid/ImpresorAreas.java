package com.ejemplo.solid;

import java.util.List;

/**
 * Responsabilidad unica: mostrar en pantalla el area de las figuras.
 */
public class ImpresorAreas {

    public void mostrar(Figura figura) {
        System.out.printf("Area del %s: %.2f%n", figura.getNombre(), figura.calcularArea());
    }

    public void mostrarTodas(List<Figura> figuras) {
        for (Figura figura : figuras) {
            mostrar(figura);
        }
    }
}
