package com.ejemplo.refactorizacion;

// calcula areas
public class FigurasSinRefactorizar {

    public static double f(String t, double a, double b) {
        double r = 0;
        if (t.equals("c")) {
            r = 3.14159 * a * a;
            System.out.println("area circulo: " + r);
        } else if (t.equals("r")) {
            r = a * b;
            System.out.println("area rectangulo: " + r);
        } else if (t.equals("t")) {
            r = a * b / 2;
            System.out.println("area triangulo: " + r);
        } else {
            System.out.println("figura no valida");
        }
        return r;
    }

    public static void main(String[] args) {
        f("c", 5, 0);
        f("r", 4, 6);
        f("t", 3, 8);
    }
}
