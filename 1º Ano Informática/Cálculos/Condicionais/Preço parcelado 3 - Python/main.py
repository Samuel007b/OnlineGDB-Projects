preco = float(input("Qual é o valor do produto à vista (R$)? "))
vezes = int(input("Em quantas parcelas você deseja comprar esse produto? "))
if vezes > 12:
    preco = preco * (1 + vezes * 0.02)
    parcela = preco / vezes
    print(f"\nO valor de cada parcela é de R$ {parcela:.2f}.")
elif vezes > 6:
    preco = preco * (1 + vezes * 0.01)
    parcela = preco / vezes
    print(f"\nO valor de cada parcela é de R$ {parcela:.2f}.")
elif vezes > 1:
    preco = preco * (1 + vezes * 0.05)
    parcela = preco / vezes
    print(f"\nO valor de cada parcela é de R$ {parcela:.2f}.")
else:
    preco = preco * 0.9
print(f"O preço final do produto será de R$ {preco:.2f}.")