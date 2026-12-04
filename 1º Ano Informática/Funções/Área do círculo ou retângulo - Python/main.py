from math import pi
def circulo(raio):
    return raio**2*pi
def retangulo(base, altura):
    return base*altura
def main():
    while True:
        print("\n----- Área de círculo e retângulo -----\n")
        print("Digite [1] para calcular a área de um  círculo;")
        print("Digite [2] para calcular a área de um retângulo;")
        print("Digite [3] para sair;")
        opcao = int(input("Qual a sua opcão? "))
        match(opcao):
            case 1:
                raio=0
                while(raio<=0):
                    raio = int(input("Indique o raio do círculo (cm): "))
                area = circulo(raio)
                print(f"A área do círculo é igual a {area} cm².\n")
            case 2:
                base=0
                altura=0
                while(base<=0):
                    base = int(input("Indique a base do retângulo (cm): "))
                while(altura<=0):
                    altura = int(input("Indique a altura do retângulo (cm): "))
                area = retangulo(base, altura)
                print(f"A área do retângulo é igual a {area} cm².\n")
            case 3:
                print("\nPrograma finalizado!")
                break
            case _:
                print("Opcão Inválida.\n")
if __name__ == '__main__':
    main()