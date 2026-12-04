# Exercício Sequencial 2 - 1º Trimestre
# Aluno: Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

potencia = float(input("Potência do compressor (kW): "))
eficiencia = float(input("Eficiência do ciclo de refrigeração (%): "))
carga_termica = float(input("Carga térmica de um ambiente (kcal): "))
capacidade = eficiencia / 100 * potencia * 860
tempo = carga_termica / capacidade
print(f"\nA capacidade de refrigeração do sistema é de {capacidade:g} kcal/h.")
print(f"O tempo necessário de refrigeração do ambiente é de {tempo:g} horas.")