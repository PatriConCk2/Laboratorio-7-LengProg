package com.ejemplo.refactorizacion;

/**
 * Muestra el area de varias figuras usando la calculadora refactorizada.
 */
public class PrincipalFiguras {

    public static void main(String[] args) {
        mostrarArea("circulo", CalculadoraAreas.calcularAreaCirculo(5));
        mostrarArea("rectangulo", CalculadoraAreas.calcularAreaRectangulo(4, 6));
        mostrarArea("triangulo", CalculadoraAreas.calcularAreaTriangulo(3, 8));
    }

    private static void mostrarArea(String nombreFigura, double area) {
        System.out.printf("Area del %s: %.2f%n", nombreFigura, area);
    }
}
