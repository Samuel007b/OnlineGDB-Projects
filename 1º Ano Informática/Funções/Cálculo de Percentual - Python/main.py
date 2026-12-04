def percentual(a, b):
    return (a/b)*100
while True:
    print("\n----- Percentual -----");
    parcela = float(input("\nDigite o valor da parcela (parte do todo): "))
    todo = float(input("Digite o valor do todo: "))
    print(f"A parcela equivale a {percentual(parcela, todo):.2f} % do todo.")
    opcao = input("\nPressione [S] para sair ou selecione outro caractere para continuar...")
    if (opcao=='s'or opcao=='S'):
        break