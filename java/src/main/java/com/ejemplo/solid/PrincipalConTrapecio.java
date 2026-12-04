package com.ejemplo.solid;

import java.util.List;

/**
 * Usa las figuras existentes y la nueva (Trapecio) sin tocar ninguna clase previa.
 */
public class PrincipalConTrapecio {

    public static void main(String[] args) {
        List<Figura> figuras = List.of(
                new Circulo(5),
                new Rectangulo(4, 6),
                new Triangulo(3, 8),
                new Trapecio(6, 4, 3));
        new ImpresorAreas().mostrarTodas(figuras);
    }
}
