"""Programa principal con las figuras base (SRP y Open/Closed)."""

from circulo import Circulo
from impresor_areas import ImpresorAreas
from rectangulo import Rectangulo
from triangulo import Triangulo


def main():
    figuras = [Circulo(5), Rectangulo(4, 6), Triangulo(3, 8)]
    ImpresorAreas().mostrar_todas(figuras)


if __name__ == "__main__":
    main()
