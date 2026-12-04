while True:
    print("\nDigite [t] para calcular o trabalho (J).")
    print("Digite [f] para calcular a força (N).")
    print("Digite [d] para calcular o deslocamento (m).")
    print("Digite [s] para encerrar o programa.\n")
    opcao = input("\nQual a sua opção? ").lower()
    match opcao:
        case 't':
            forca = float(input("Qual é a força (N)? "))
            deslocamento = float(input("Qual é o deslocamento (m)? "))
            trabalho = forca * deslocamento
            print(f"\nO trabalho equivale a {trabalho:g} J.")
        case 'f':
            deslocamento = float(input("Qual é o deslocamento (m)? "))
            trabalho = float(input("Qual é o trabalho (J)? "))
            forca = trabalho/deslocamento
            print(f"\nA força equivale a {forca:g} N.")
        case 'd':
            forca = float(input("Qual é a força (N)? "))
            trabalho = float(input("Qual é o trabalho (J)? "))
            deslocamento = trabalho/forca
            print(f"O deslocamento equivale a {deslocamento:g} m.")
        case 's':
            print("Programa finalizado!")
            break
        case _:
            print("Opção inválida!")