# Exercício Repetição 2 - 2º Trimestre
# Alunos: Ana Luiza Vieira Almeida
#         David André Santos Oliveira
#         Emanoel Mendes Pereira dos Santos
#         Maria Clara Almeida Araújo
#         Mary Indiny Alves Magalhães
#         Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B
print("---------- IMCC ----------\n")
total_caes = 0
while total_caes<=0:
    total_caes = int(input("Qual a quantidade de cachorros? "))
print("\n")
caes_acima_peso=caes_peso_ideal=caes_abaixo_peso=imcc_acima_peso=imcc_peso_ideal=imcc_abaixo_peso=racao_acima_peso=racao_peso_ideal=racao_abaixo_peso=0
for d in range(1, total_caes+1):
    massa = 0
    while massa<=0:
        massa = float(input(f"Peso do {d}º cachorro (kg): "))
    altura = 0
    while altura<=0:
        altura = float(input(f"Altura (medida da nuca, ao longo da coluna, até a ponta da pata traseira) do {d}º cachorro (m): "))
    imcc = massa/pow(altura, 2)
    racao = 15 * massa * (22/imcc)
    print(f"O IMCC do {d}º cachorro é igual a {imcc:g} kg/m².")
    if imcc>=24:
        print(f"O {d}º cachorro está acima do peso.")
        caes_acima_peso+=1
        imcc_acima_peso+=imcc
        racao_acima_peso+=racao
    elif imcc>=20:
        print(f"O {d}º cachorro está com o peso ideal.")
        caes_peso_ideal+=1
        imcc_peso_ideal+=imcc
        racao_peso_ideal+=racao
    else:
        print(f"O {d}º cachorro está abaixo do peso.")
        caes_abaixo_peso+=1
        imcc_abaixo_peso+=imcc
        racao_abaixo_peso+=racao
    print(f"A quantidade de ração diária recomendada para o {d}º cachorro é de {racao:g} g/dia.\n")
print("\n---------- Relatório ----------")
print("\nCachorros acima do peso:")
print(f"Cerca de {caes_acima_peso:d} cachorros estão acima do peso ideal.")
if caes_acima_peso>0:
    print(f"O IMCC médio dos cachorros acima do peso é igual a {imcc_acima_peso/caes_acima_peso:g} kg/m².")
    print(f"O consumo total diário de ração dos cachorros acima do peso é igual a {racao_acima_peso:g} g.")
print("\nCachorros com o peso ideal:")
print(f"Cerca de {caes_peso_ideal:d} cachorros estão com o peso ideal.")
if caes_peso_ideal>0:
    print(f"O IMCC médio dos cachorros com o peso ideal é igual a {imcc_peso_ideal/caes_peso_ideal:g} kg/m².")
    print(f"O consumo total diário de ração dos cachorros com o peso ideal é igual a {racao_peso_ideal:g} g.")
print("\nCachorros abaixo do peso:")
print(f"Cerca de {caes_abaixo_peso:d} cachorros estão abaixo do peso ideal.")
if caes_abaixo_peso>0:
    print(f"O IMCC médio dos cachorros abaixo do peso é igual a {imcc_abaixo_peso/caes_abaixo_peso:g} kg/m².")
    print(f"O consumo total diário de ração dos cachorros abaixo do peso é igual a {racao_abaixo_peso:g} g.")