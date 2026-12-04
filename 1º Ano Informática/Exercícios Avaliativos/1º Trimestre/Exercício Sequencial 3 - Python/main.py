# Exercício Sequencial 3 - 1º Trimestre
# Aluno: Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

consumo_total = float(input("Qual é o consumo total (kWh): "))
percentual_consumo_pico = float(input("Indique o percentual de consumo em horário de pico (%): "))
tarifa_base = float(input("Qual a tarifa base (R$/kWh): "))
tarifa_pico = float(input("Indique o percentual de acréscimo à tarifa base para o horário de pico (%): "))
conta_pico = percentual_consumo_pico/100 * consumo_total * tarifa_base * (1 + tarifa_pico/100)
conta_fora_pico = (1 - percentual_consumo_pico/100) * consumo_total * tarifa_base
conta_total = conta_pico + conta_fora_pico
percentual_pico = conta_pico / conta_total * 100
percentual_fora_pico = conta_fora_pico / conta_total * 100
print(f"\nO valor total da conta foi de R$ {conta_total:.2f}.")
print(f"O valor da conta dentro do horário de pico foi de R$ {conta_pico:.2f}, o que corresponde a {percentual_pico:.2f} % do valor total da conta.")
print(f"O valor da conta fora do horário de pico foi de R$ {conta_fora_pico:.2f}, o que corresponde a {percentual_fora_pico:.2f} % do valor total da conta.")