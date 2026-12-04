while True:
    print("\nDigite [c] para converter de Cavalo Vapor para Watts (cv --> W).")
    print("Digite [w] para converter de Watts para Cavalo Vapor (W --> cv).")
    print("Digite [s] para encerrar o programa.")
    opcao = input("\nQual a sua opção? ").lower() # .lower() para aceitar opcão em maiúsculo (C, W, S...)
    match opcao:
        case 'c':
            cv = float(input("\nValor em Cavalo Vapor (cv): "))
            W = cv*735.4987
            print(f"Isso equivale a {W} W.")
        case 'w':
            W = float(input("\nValor em Watts (W): "))
            cv = W/735.4987
            print(f"Isso equivale a {cv} cv.")
        case 's':
            print("Programa finalizado!")
            break
        case _:
            print("Opção inválida!")
