nome = input("Qual o nome do produto? ")
preco_vista = float(input("Qual o preço desse produto à vista (R$)? "))
parcelas = int(input("Você deseja comprar o produto em 6 ou 12 parcelas? "))
if 6 == parcelas:
    preco_final = preco_vista * 1.1
if 12 == parcelas:
    preco_final = preco_vista * 1.2
valor_parcela = preco_final / parcelas
print(f"\nO produto {nome} custará R$ {preco_final:.2f} ao todo e será dividido em {parcelas} vezes de R$ {valor_parcela:.2f}.")