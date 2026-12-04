package com.ejemplo.solid;

/**
 * Abstraccion base: toda figura sabe calcular su propia area.
 */
public interface Figura {

    String getNombre();

    double calcularArea();
}
