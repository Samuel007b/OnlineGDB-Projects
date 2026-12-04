while True:
    print("\n----- Movimento Retilíneo Uniformemente Variado -----\n")
    print("Digite [i] para calcular a velocidade inicial (m/s);")
    print("Digite [f] para calcular a velocidade final(m/s);")
    print("Digite [a] para calcular a aceleração(m/s²);")
    print("Digite [t] para calcular o tempo (s);")
    print("Digite [s] para sair.")
    opcao = input("Qual a sua opção? ").lower()
    match opcao:
        case 'i':
            v_final = float(input("\nQual é a velocidade final (m/s)? "))
            aceleracao = float(input("Qual é a aceleração (m/s²)? "))
            tempo = float(input("Qual é o tempo (s)? "))
            v_inicial = v_final - aceleracao*tempo
            print(f"\nA velocidade inicial é igual a {v_inicial:g} m/s.\n")
        case 'f':
            v_inicial = float(input("\nQual é a velocidade inicial (m/s)? "))
            aceleracao = float(input("Qual é a aceleração (m/s²)? "))
            tempo = float(input("Qual é o tempo (s)? "))
            v_final = v_inicial + aceleracao*tempo
            print(f"\nA velocidade final é igual a {v_final:g} m/s.\n")
        case 'a':
            v_inicial = float(input("\nQual é a velocidade inicial (m/s)? "))
            v_final = float(input("Qual é a velocidade final (m/s)? "))
            tempo = float(input("Qual é o tempo (s)? "))
            aceleracao = (v_final-v_inicial) / tempo
            print(f"\nA aceleração é igual a {aceleracao:g} m/s².\n")
        case 't':
            v_inicial = float(input("\nQual é a velocidade inicial (m/s)? "))
            v_final = float(input("Qual é a velocidade final (m/s)? "))
            aceleracao = float(input("Qual é a aceleração (m/s²)? "))
            tempo = (v_final-v_inicial) / aceleracao
            print(f"\nO tempo é igual a {tempo:g} s.\n")
        case 's':
            print("\nPrograma finalizado!")
            break
        case _:
            print("\nOpção inválida!")