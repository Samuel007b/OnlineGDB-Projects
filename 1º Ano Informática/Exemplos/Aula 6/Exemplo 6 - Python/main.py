while True:
    print("\n-----Fatorial-----")
    numero = int(input("Fatorial de qual número? "))
    fatorial = 1
    for i in range(numero, 1, -1):
        fatorial*=i
    print(f"{numero}! = {fatorial}.")
    controle = input("[Enter] para repetir ou outra entrada para encerrar... ")
    if controle!="":
        break