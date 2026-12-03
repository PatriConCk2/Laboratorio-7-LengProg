package com.ejemplo.refactorizacion;

/**
 * Calcula el area de figuras geometricas (version refactorizada).
 */
public final class CalculadoraAreas {

    private CalculadoraAreas() {
    }

    public static double calcularAreaCirculo(double radio) {
        validarMedidas(radio);
        return Math.PI * radio * radio;
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        validarMedidas(base, altura);
        return base * altura;
    }

    public static double calcularAreaTriangulo(double base, double altura) {
        validarMedidas(base, altura);
        return base * altura / 2;
    }

    private static void validarMedidas(double... medidas) {
        for (double medida : medidas) {
            if (medida <= 0) {
                throw new IllegalArgumentException("Las medidas deben ser mayores que cero.");
            }
        }
    }
}
