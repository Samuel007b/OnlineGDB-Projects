# Exercício Sequencial 1 - 1º Trimestre
# Aluno: Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

eletrons = float(input("Quantidade de elétrons: "))
forca_eletrostatica = float(input("Valor da força eletrostática (N): "))
carga_teste_C = eletrons * 1.6e-19
carga_teste_pC = eletrons * 1.6e-7
campo_eletrico = forca_eletrostatica/carga_teste_C
print("\nA carga de teste é de %g pC." % (carga_teste_pC))
print("O campo elétrico é de %g N/C." % (campo_eletrico))