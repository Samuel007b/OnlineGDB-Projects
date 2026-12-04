# Exercício Funções 1 - 3º Trimestre
# Alunos: Allefi Peniel Silva Mendes
#         Emanuelle Ferraz de Oliveira
#         Maria Clara Gomes Cardoso
#         Ryanderson Henzyo Souza
#         Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

def entraAluno():
    aluno = {}
    aluno['nome'] = input("Nome: ")
    while True:
        aluno['idade'] = int(input("Idade: "))
        if aluno['idade']>0:
            break
    while True:
        aluno['nota'] = float(input("Nota (0-100): "))
        if 0<=aluno['nota']<=100:
            break
    return aluno
def saiAluno(aluno):
    print(f"Nome: {aluno['nome']}")
    print(f"Idade: {aluno['idade']} anos")
    print(f"Nota: {aluno['nota']:.2f} pts")
def entraTurma(quant_alunos):
    turma = []
    for i in range(0, quant_alunos):
        print(f"\n{i+1}º aluno:")
        turma.append(entraAluno())
    return turma
def saiTurma(turma):
    for i in range(0, quant_alunos):
        print(f"\n{i+1}º aluno:")
        saiAluno(aluno)
        print("\n")
def mediaTurma(turma, quant_alunos):
    soma=0
    for aluno in turma:
        soma+=aluno['nota']
    return soma/quant_alunos
def encontraMenorNota(turma, quant_alunos):
    pior_aluno=turma[0]
    for aluno in turma:
        if aluno['nota']<pior_aluno['nota']:
            pior_aluno=aluno
    return pior_aluno

def main():
    print("\n---------- Enturmação de Alunos ----------");
    opcao=0
    while(opcao!=4):
        quant_alunos=0
        while(quant_alunos<2):
            quant_alunos = int(input("\nNúmero de alunos: "))
            if (quant_alunos<2):
                print("Mínimo de dois alunos para formar uma turma.")
        turma = entraTurma(quant_alunos)
        while True:
            print("\nMenu:")
            print("Digite [1] para entrar com nova turma;")
            print("Digite [2] para obter média geral da turma;")
            print("Digite [3] para encontrar o aluno com a menor nota;")
            print("Digite [4] para encerrar o programa;")
            opcao = int(input("Qual a sua opcão? "))
            match opcao:
                case 1:
                    print("\n----- Nova turma -----")
                    break
                case 2:
                    print(f"\nMédia geral da turma: {mediaTurma(turma, quant_alunos):.2f} pts.")
                case 3:
                    print("\nAluno com a pior nota:")
                    saiAluno(encontraMenorNota(turma, quant_alunos))
                case 4:
                    print("\nPrograma finalizado!")
                    break
                case _:
                    print("\nOpcão Inválida!\n")
if __name__ == '__main__':
    main()