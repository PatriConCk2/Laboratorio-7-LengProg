package com.ejemplo.tdd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumeroPrimoTest {

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 7, 11, 13, 97})
    void numerosPrimosDevuelvenVerdadero(int numero) {
        assertTrue(NumeroPrimo.esPrimo(numero));
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 6, 9, 15, 100})
    void numerosCompuestosDevuelvenFalso(int numero) {
        assertFalse(NumeroPrimo.esPrimo(numero));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 0, -7})
    void numerosMenoresQueDosNoSonPrimos(int numero) {
        assertFalse(NumeroPrimo.esPrimo(numero));
    }
}
