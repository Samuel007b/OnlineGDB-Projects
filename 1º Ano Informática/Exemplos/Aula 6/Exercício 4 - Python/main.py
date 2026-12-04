while True:
    print("\n----- Progressão Aritmética -----");
    prim_elem = float(input("Qual é o primeiro elemento da progressão? "))
    razao = float(input("Qual é a razão da progressão? "))
    quantidade = int(input("Quantos elementos possui a sequência? "))
    pos_elem = int(input("A partir de qual elemento a progressão iniciará? "))
    for x in range(pos_elem, quantidade+pos_elem):
        a_x = prim_elem + (x-1) * razao
        print(f"{x}º elemento: {a_x:g}")
    while True:
        opcao = input("Deseja continuar [s/n]? ").lower()
        if opcao=='n' or opcao=='s':
            break
    if opcao=='n':
        break