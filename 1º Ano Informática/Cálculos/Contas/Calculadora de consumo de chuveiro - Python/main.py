W = float(input("Potência do chuveiro (W)?: "))
m = float(input("Duração média de um banho (min)?: "))
n = float(input("Número médio de banhos por dia?: "))
d = float(input("Número de dias?: "))
consumo = W * m * n * d/60000
gasto = consumo * 1.12
print(f"Consumo total = {consumo:g} kWh\n")
print("Despeza total = %g reais" % (gasto))