"""Usa las figuras existentes y la nueva (Trapecio) sin tocar ninguna clase previa."""

from circulo import Circulo
from impresor_areas import ImpresorAreas
from rectangulo import Rectangulo
from trapecio import Trapecio
from triangulo import Triangulo


def main():
    figuras = [Circulo(5), Rectangulo(4, 6), Triangulo(3, 8), Trapecio(6, 4, 3)]
    ImpresorAreas().mostrar_todas(figuras)


if __name__ == "__main__":
    main()
