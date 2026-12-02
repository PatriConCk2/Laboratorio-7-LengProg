from figura import Figura


class Triangulo(Figura):
    nombre = "triangulo"

    def __init__(self, base, altura):
        if base <= 0 or altura <= 0:
            raise ValueError("Las medidas deben ser mayores que cero.")
        self.base = base
        self.altura = altura

    def calcular_area(self):
        return self.base * self.altura / 2
