deslocamento = float(input("Informe o deslocamento volumétrico (cm³): "))
rotacoes = float(input("Informe a quantidade de rotações por minuto (rpm): "))
volume = float(input("Qual o volume máximo do reservatório (L)? "))
vazao = deslocamento * rotacoes
tempo = volume*1000 / vazao
print(f"Essa bomba possui uma vazão de {vazao:.2f} cm³/min e leva {tempo:.2f} min para encher o reservatório.")