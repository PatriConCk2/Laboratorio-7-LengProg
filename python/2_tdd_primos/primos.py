"""Funcion para determinar si un numero entero es primo."""

import math

MENOR_NUMERO_PRIMO = 2


def es_primo(numero):
    """Devuelve True si el numero es primo y False en caso contrario."""
    if numero < MENOR_NUMERO_PRIMO:
        return False
    limite = math.isqrt(numero)
    for divisor in range(2, limite + 1):
        if numero % divisor == 0:
            return False
    return True
