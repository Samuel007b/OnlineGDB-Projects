produto = input("Qual o nome do produto? ")
preco_unidade = float(input("Qual o preço unitário? R$ "))
quantidade = float(input("Quantas unidades você comprou? "))
preco_total = preco_unidade * quantidade
print(f"O total gasto é de R$ {preco_total} com {produto}")