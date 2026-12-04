package com.ejemplo.solid;

/**
 * Nueva figura agregada sin modificar el codigo existente.
 */
public class Trapecio implements Figura {

    private final double baseMayor;
    private final double baseMenor;
    private final double altura;

    public Trapecio(double baseMayor, double baseMenor, double altura) {
        if (baseMayor <= 0 || baseMenor <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Las medidas deben ser mayores que cero.");
        }
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
    }

    @Override
    public String getNombre() {
        return "trapecio";
    }

    @Override
    public double calcularArea() {
        return (baseMayor + baseMenor) * altura / 2;
    }
}
