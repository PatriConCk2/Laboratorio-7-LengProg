import math

from figura import Figura


class Circulo(Figura):
    nombre = "circulo"

    def __init__(self, radio):
        if radio <= 0:
            raise ValueError("El radio debe ser mayor que cero.")
        self.radio = radio

    def calcular_area(self):
        return math.pi * self.radio ** 2
