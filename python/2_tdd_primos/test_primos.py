"""Pruebas unitarias de la funcion es_primo."""

import pytest

from primos import es_primo


@pytest.mark.parametrize("numero", [2, 3, 5, 7, 11, 13, 97])
def test_numeros_primos(numero):
    assert es_primo(numero) is True


@pytest.mark.parametrize("numero", [4, 6, 9, 15, 100])
def test_numeros_compuestos(numero):
    assert es_primo(numero) is False


@pytest.mark.parametrize("numero", [1, 0, -7])
def test_numeros_menores_que_dos_no_son_primos(numero):
    assert es_primo(numero) is False
