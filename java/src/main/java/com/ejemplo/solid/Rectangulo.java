package com.ejemplo.solid;

public class Rectangulo implements Figura {

    private final double base;
    private final double altura;

    public Rectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Las medidas deben ser mayores que cero.");
        }
        this.base = base;
        this.altura = altura;
    }

    @Override
    public String getNombre() {
        return "rectangulo";
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}
