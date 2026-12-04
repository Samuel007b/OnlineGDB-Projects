import math

l = float(input("Quantas unidades possui o lado do quadrado? "))
p = 4*l
a = l*l
d = math.sqrt(2*l*l)
print(f"O quadrado possui de lado {l:g}, possui P (perímetro) = {p:g}, A (área) = {a:g} e D (diagonal) = {d:g}.")