def Saque(saldo, saque):
    return saldo-saque
def Deposito(saldo, deposito):
    return saldo+deposito
print("\n----- Saldo do Banco -----\n");
saldo = float(input("Informe seu saldo do banco (R$): "))
while True:
    print("Digite [1] para calcular o saldo após um saque;\nDigite [2] para calcular o saldo após um depósito;\nDigite [3] para sair.");
    opcao = int(input("Qual a sua opcão? "))
    match opcao:
        case 1:
            saque = -1
            while saque<0 or saque>saldo:
                saque = float(input("Valor do saque (R$): "))
                if saque>saldo:
                    print("Saque insuficiente!")
            saldo=Saque(saldo,saque)
            print(f"Seu novo saldo é de R$ {saldo:.2f}.\n")
        case 2:
            deposito = -1
            while deposito<0:
                deposito = float(input("Valor do depósito (R$): "))
            saldo=Deposito(saldo,deposito)
            print(f"Seu novo saldo é de R$ {saldo:.2f}.\n")
        case 3:
            print("Programa Finalizado!")
            break
        case _:
            print("Opção Inválida!\n")