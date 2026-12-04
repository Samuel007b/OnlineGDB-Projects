preço_dólar = float(input("Preço do produto em dólar (U$): "))
cotação = float(input("Câmbio atual do dólar em real (R$): "))
taxa_ganho = float(input("Percentual de ganho almejado: "))
taxa_importação = 1.6
preço_real = preço_dólar * cotação * taxa_importação * (taxa_ganho/100+1)
print("Valor final do produto = R$ %g." % (preço_real))