from math import pi, sqrt
st = float(input("Digite a área total (cm²): "))
r  = sqrt(st/pi)
d = 2*r
l = sqrt(d**2/2)
sb = l**2
sc = st-sb
print(f"Área branca = {sb:.2f} cm²")
print(f"Área cinza = {sc:.2f} cm²")