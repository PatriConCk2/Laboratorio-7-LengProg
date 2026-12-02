"""Nueva figura agregada sin modificar el codigo existente."""

from figura import Figura


class Trapecio(Figura):
    nombre = "trapecio"

    def __init__(self, base_mayor, base_menor, altura):
        if base_mayor <= 0 or base_menor <= 0 or altura <= 0:
            raise ValueError("Las medidas deben ser mayores que cero.")
        self.base_mayor = base_mayor
        self.base_menor = base_menor
        self.altura = altura

    def calcular_area(self):
        return (self.base_mayor + self.base_menor) * self.altura / 2
