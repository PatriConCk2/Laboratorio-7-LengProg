"""Responsabilidad unica: mostrar en pantalla el area de las figuras."""


class ImpresorAreas:
    def mostrar(self, figura):
        print(f"Area del {figura.nombre}: {figura.calcular_area():.2f}")

    def mostrar_todas(self, figuras):
        for figura in figuras:
            self.mostrar(figura)
