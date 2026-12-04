# Item A
saldo_inicial = float(input("Qual é o saldo da aplicação (R$)? "))
saldo_final = saldo_inicial * 1.01
print(f"O saldo final será de R$ {saldo_final:.2f}.\n")

# Item B
n1 = float(input("\n1º número: "))
n2 = float(input("2º número: "))
n3 = float(input("3º número: "))
n4 = float(input("4º número: "))
media_ponderada = (n1*1 + n2*2 + n3*3 + n4*4)/10
print(f"A média ponderada destes números é {media_ponderada:g}.")