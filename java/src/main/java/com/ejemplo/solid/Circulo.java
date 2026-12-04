package com.ejemplo.solid;

public class Circulo implements Figura {

    private final double radio;

    public Circulo(double radio) {
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser mayor que cero.");
        }
        this.radio = radio;
    }

    @Override
    public String getNombre() {
        return "circulo";
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
