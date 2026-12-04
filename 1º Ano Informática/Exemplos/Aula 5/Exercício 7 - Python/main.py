salario = float(input("Qual é o valor do salário mínimo (R$)? "))
consumo = float(input("Quantidade de quilowatts consumidos (kW): "))
preco_kW = salario/1000
conta_inicial = consumo * preco_kW
conta_final = conta_inicial * 0.9
print(f"O valor a ser pago com desconto é de R$ {conta_final:.2f}.")