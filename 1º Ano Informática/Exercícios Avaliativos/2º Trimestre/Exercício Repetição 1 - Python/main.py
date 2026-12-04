# Exercício Repetição 1 - 2º Trimestre
# Alunos: Felipe Santos Oliveira
#         Jean Souza Santos
#         Larissa Pereira Santos
#         Maria Clara Almeida Araújo
#         Mary Indiny Alves Magalhães
#         Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

while True:
    print("\n----- Somatório e Produtório -----\n")
    print("Digite [S] para calcular o somatório das parcelas;")
    print("Digite [P] para calcular o produtório das parcelas;")
    print("Digite [E] para encerrar o programa.")
    opcao = input("Qual a sua opção? ").lower()
    match opcao:
        case 's':
            parcelas = 0
            while parcelas<2:
                parcelas = int(input("\nQuantidade de parcelas: "))
            somatorio = 0
            for d in range(1, parcelas+1):
                valor = float(input(f"{d}ª parcela: "))
                somatorio+=valor
            print(f"\nO somatório dessas parcelas é igual a {somatorio:g}.")
        case 'p':
            parcelas = 0
            while parcelas<2:
                parcelas = int(input("\nQuantidade de parcelas: "))
            produtorio = 1
            for d in range(1, parcelas+1):
                valor = float(input(f"{d}ª parcela: "))
                produtorio*=valor
            print(f"\nO produtório dessas parcelas é igual a {produtorio:g}.")
        case 'e':
            print("\nPrograma finalizado!")
            break
        case _:
            print("\nOpção Inválida!")