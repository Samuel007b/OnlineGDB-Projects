import math
def Circulo(raio):
    return pow(raio,2)*math.pi
def Retangulo(base, altura):
    return base*altura
def Triangulo(base, altura):
    return base*altura/2
while True:
    print("\n----- Área de polígonos -----\n");
    print("Digite [1] para calcular a área de um círculo;\nDigite [2] para calcular a área de um retângulo;\nDigite [3] para calcular a área de um triângulo;\nDigite [4] para sair.");
    opcao = int(input("Qual a sua opcão? "))
    match opcao:
        case 1:
            print("\nCírculo:")
            cir_raio = -1
            while(cir_raio<0):
                cir_raio = float(input("Indique o raio do círculo (cm): "))
            cir_area = Circulo(cir_raio)
            print(f"A área desse círculo é igual a {cir_area:g} cm².\n")
        case 2:
            print("\nRetângulo:")
            ret_base = -1
            while(ret_base<0):
                ret_base = float(input("Indique a base do retângulo (cm): "))
            ret_altura = -1
            while(ret_altura<0):
                ret_altura = float(input("Indique a altura do retângulo (cm): "))
            ret_area = Retangulo(ret_base, ret_altura);
            print(f"A área desse retângulo é igual a {ret_area:g} cm².\n")
        case 3:
            print("\nTriângulo:")
            tri_base = -1
            while(tri_base<0):
                tri_base = float(input("Indique a base do triângulo (cm): "))
            tri_altura = -1
            while(tri_altura<0):
                tri_altura = float(input("Indique a altura do triângulo (cm): "))
            tri_area = Triangulo(tri_base, tri_altura)
            print(f"A área desse triângulo é igual a {tri_area:g} cm².\n")
        case 4:
            print("Programa Finalizado!")
            break
        case _:
            print("Opção Inválida!\n")