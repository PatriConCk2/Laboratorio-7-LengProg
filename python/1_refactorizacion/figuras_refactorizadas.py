"""Calculo del area de figuras geometricas (version refactorizada)."""

import math


def validar_medidas(*medidas):
    """Lanza ValueError si alguna medida no es mayor que cero."""
    for medida in medidas:
        if medida <= 0:
            raise ValueError("Las medidas deben ser mayores que cero.")


def calcular_area_circulo(radio):
    """Devuelve el area de un circulo a partir de su radio."""
    validar_medidas(radio)
    return math.pi * radio ** 2


def calcular_area_rectangulo(base, altura):
    """Devuelve el area de un rectangulo."""
    validar_medidas(base, altura)
    return base * altura


def calcular_area_triangulo(base, altura):
    """Devuelve el area de un triangulo."""
    validar_medidas(base, altura)
    return base * altura / 2


def mostrar_area(nombre_figura, area):
    """Imprime el area de una figura con dos decimales."""
    print(f"Area del {nombre_figura}: {area:.2f}")


def main():
    mostrar_area("circulo", calcular_area_circulo(5))
    mostrar_area("rectangulo", calcular_area_rectangulo(4, 6))
    mostrar_area("triangulo", calcular_area_triangulo(3, 8))


if __name__ == "__main__":
    main()
