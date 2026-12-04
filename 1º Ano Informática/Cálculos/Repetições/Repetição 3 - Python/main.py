while True:
    medida = float(input("Medida (m): "))
    print(f"{medida:g} m = {medida/1000:g} km")
    opcao = input("[Enter] para repetir ou outra entrada para encerrar... ")
    if opcao!="":
        break