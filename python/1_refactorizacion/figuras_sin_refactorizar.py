# calcula areas
def f(t, a, b=0):
    if t == "c":
        r = 3.14159 * a * a
        print("area circulo:", r)
        return r
    elif t == "r":
        r = a * b
        print("area rectangulo:", r)
        return r
    elif t == "t":
        r = a * b / 2
        print("area triangulo:", r)
        return r
    else:
        print("figura no valida")


f("c", 5)
f("r", 4, 6)
f("t", 3, 8)
