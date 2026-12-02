# Guia 7 - Control de versiones, calidad de codigo y TDD

Curso: Lenguajes de Programacion (UAIN1288P)

Repositorio con los ejercicios de la Guia N.° 7, desarrollados en Python y en Java.

## Estructura

| Carpeta | Contenido |
|---|---|
| `python/1_refactorizacion` | Area de figuras: version sin refactorizar y version refactorizada |
| `python/2_tdd_primos` | Funcion `es_primo` con TDD (pytest) |
| `python/3_solid` | Figuras redisenadas con SRP y Open/Closed |
| `java/` | Proyecto Maven con los mismos tres ejercicios (JUnit 5) |

## Ramas

| Rama | Contenido |
|---|---|
| `python-refactor` | Refactorizacion de figuras (Python) |
| `python-tdd` | TDD de numeros primos (Python) |
| `python-solid` | Principios SOLID (Python) |
| `java-refactor` | Proyecto Maven y refactorizacion (Java) |
| `java-tdd` | TDD de numeros primos (Java) |
| `java-solid` | Principios SOLID (Java) |

## Como ejecutar

Python (dentro de cada carpeta de `python/`):

```
python figuras_refactorizadas.py
python -m pytest
python principal_solid.py
```

Java (dentro de `java/`):

```
mvn test
```

## Integrantes

| Integrante | Aporte |
|---|---|
| Patrick | Python: repositorio inicial, refactorizacion y TDD |
| Piero | Python: principios SOLID |
| Elena | Java: proyecto Maven y refactorizacion |
| Claudia | Java: TDD (fases Red y Green) |
| Marco | Java: TDD (fase Refactor) y union a main |
| Sadith | Java: principios SOLID |