def fatorial(numero):
    for i in range(i=numero; i>1; i--):
        result*=i
    return result
def main():
    print("Programa para calcular o fatorial\n")
    num = int(input("Digite um número inteiro: "))
    fatorial = fatorial(num)
    print(f"O fatorial de {num} é {fatorial}.\n")
if __name__ == '__main__':
    main()