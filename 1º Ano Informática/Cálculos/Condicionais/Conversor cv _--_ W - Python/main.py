print("Digite [1] para converter de Cavalo Vapor para Watts (cv --> W).")
print("Digite [2] para converter de Watts para Cavalo Vapor (W --> cv).")
print("Digite outro caractere para encerrar o programa.")
opcao = int(input("\nQual a sua opção? "))
if opcao==1:
    cv = float(input("\nValor em Cavalo Vapor (cv): "))
    W = cv*735.4987
    print(f"Isso equivale a {W} W.")
elif opcao==2:
    W = float(input("\nValor em Watts (W): "))
    cv = W/735.4987
    print(f"Isso equivale a {cv} cv.")
else:
    print("Programa finalizado!")