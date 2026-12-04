def entraAtleta():
    novoAtleta={}
    novoAtleta['nome'] = input("Nome: ")
    novoAtleta['massa'] = float(input("Massa (kg): "))
    novoAtleta["altura"] = float(input("Altura (m): "))
    return novoAtleta
def entraEquipe(tamanho):
    equipe=[]
    for i in range(1, tamanho+1):
        print(5*'-', f"{i}º atleta", 5*'-')
        equipe.append(entraAtleta())
    return equipe
def saiAtleta(atleta):
    print("Nome: "+atleta['nome'])
    print(f"Massa: {atleta['massa']:.1f} kg")
    print(f"Altura: {atleta['altura']:.2f} m")
def saiEquipe(equipe):
    for i in range(len(equipe)):
        print(5*'*', f"{i+1}º atleta", 5*'*')
        saiAtleta(equipe[i])
def calcIMC(atleta):
    return atleta['massa']/atleta['altura']**2
def maiorIMC(equipe):
    maior = equipe[0]
    for atleta in equipe[1:]:
        if calcIMC(maior) < calcIMC(atleta):
            maior = atleta
    return maior
def main():
    opcao='1'
    while opcao!='4':
        match opcao:
            case'1':
                while True:
                    tamanho = int(input("Tamanho da equipe: "))
                    if tamanho>1:
                        break
                    else:
                        print("Mínimo de 2 atletas.\n")
                equipe = entraEquipe(tamanho)
            case'2':
                print("\nEquipe:")
                saiEquipe(equipe)
            case'3':
                atleta = maiorIMC(equipe)
                saiAtleta(atleta)
                
            case '4':
                break
        print("\n[1] Nova equipe\n[2] Exibe equipe\n[3] Atleta maior IMC\n[4] Sair\n")
        opcao = input("Opção: ")
if __name__ == '__main__':
    main()