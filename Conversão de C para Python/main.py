class Aluno:
    def __init__(self):
        self.nome = ""
        self.nota = 0.0
        self.idade = 0
def entra_aluno(end_aluno):
    end_aluno.nome = input("Nome: ")
    while True:
        end_aluno.idade = int(input("Idade: "))
        if end_aluno.idade > 0:
            break
    while True:
        end_aluno.nota = float(input("Nota (0-100): "))
        if 0 <= end_aluno.nota <= 100:
            break

def sai_aluno(aluno):
    print(f"\nNome: {aluno.nome}")
    print(f"Idade: {aluno.idade}")
    print(f"Nota: {aluno.nota:.2f}")

def entra_turma(turma):
    for i in range(len(turma)):
        print(f"\n{i + 1}º aluno:\n")
        entra_aluno(turma[i])

def sai_turma(turma):
    for i in range(len(turma)):
        print(f"\n{i + 1}º aluno:", end="")
        sai_aluno(turma[i])
        print("\n")

def media_turma(turma):
    soma = sum(aluno.nota for aluno in turma)
    return soma / len(turma)

def encontra_menor_nota(turma):
    pior = turma[0]
    for aluno in turma[1:]:
        if aluno.nota < pior.nota:
            pior = aluno
    return pior

def main():
    print("\n---------- Enturmação de Alunos ----------\n")
    opcao = 0
    while True:
        tamanho = 0
        while True:
            tamanho = int(input("Número de alunos: "))
            if tamanho < 2:
                print("Mínimo de dois alunos para formar uma turma.\n")
            else:
                break
        nova_turma = [Aluno() for _ in range(tamanho)]
        entra_turma(nova_turma)
        while True:
            print("\nMenu:")
            print("Digite [1] para entrar com nova turma;")
            print("Digite [2] para obter média geral da turma;")
            print("Digite [3] para encontrar o aluno com a menor nota;")
            print("Digite [4] para encerrar o programa;")
            opcao = int(input("Qual a sua opção? "))
            if opcao == 1:
                print("\n----- Nova turma -----\n")
                break
            elif opcao == 2:
                print(f"\nMédia geral da turma: {media_turma(nova_turma):.2f}.\n")
            elif opcao == 3:
                print("\nAluno com a pior nota:")
                sai_aluno(encontra_menor_nota(nova_turma))
                print("\n")
            elif opcao == 4:
                print("\nPrograma finalizado!")
                return
            else:
                print("\nOpção Inválida!\n")

if __name__ == "__main__":
    main()