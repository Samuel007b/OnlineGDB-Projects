repete = True
conta=0
numerador=0
denominador=0
print("\n----- Média Ponderada -----")
while repete:
    conta+=1
    peso = float(input(f"\n{conta}º peso: "))
    valor = float(input(f"{conta}º valor: "))
    numerador+=peso*valor
    denominador+=peso
    while True:
        opcao = input("Novo valor e peso [s/n]? ").lower()
        if opcao=='s':
            break
        elif opcao=='n':
            repete = False
            break
print(f"\nA média ponderada é igual a {numerador/denominador:g}.")