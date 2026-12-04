package com.ejemplo.tdd;

/**
 * Determina si un numero entero es primo.
 */
public final class NumeroPrimo {

    private static final int MENOR_NUMERO_PRIMO = 2;

    private NumeroPrimo() {
    }

    public static boolean esPrimo(int numero) {
        if (numero < MENOR_NUMERO_PRIMO) {
            return false;
        }
        for (long divisor = 2; divisor * divisor <= numero; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
