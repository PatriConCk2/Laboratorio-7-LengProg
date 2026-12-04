package com.ejemplo.solid;

import java.util.List;

/**
 * Programa principal con las figuras base (SRP y Open/Closed).
 */
public class PrincipalSolid {

    public static void main(String[] args) {
        List<Figura> figuras = List.of(
                new Circulo(5),
                new Rectangulo(4, 6),
                new Triangulo(3, 8));
        new ImpresorAreas().mostrarTodas(figuras);
    }
}
