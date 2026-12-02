"""Abstraccion base de las figuras geometricas."""

from abc import ABC, abstractmethod


class Figura(ABC):
    """Toda figura debe saber calcular su propia area."""

    nombre = "figura"

    @abstractmethod
    def calcular_area(self):
        """Devuelve el area de la figura."""
