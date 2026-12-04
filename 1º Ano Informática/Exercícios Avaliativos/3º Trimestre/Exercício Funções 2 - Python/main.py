# Exercício Funções 2 - 3º Trimestre
# Alunos: Allefi Peniel Silva Mendes
#         Emanuelle Ferraz de Oliveira
#         Maria Clara Gomes Cardoso
#         Ryanderson Henzyo Souza
#         Samuel Miranda de Carvalho
# Turma: 1º Ano Informática B

def entraLiquido():
    liquido={}
    liquido['nome'] = input("Nome: ")
    while True:
        liquido['volume'] = float(input("Volume (mL): "))
        if liquido['volume']>0:
            break
    while True:
        liquido['densidade'] = float(input("Densidade (g/cm³): "))
        if liquido['densidade']>0:
            break
    liquido['massa'] = liquido['densidade']*liquido['volume']
    return liquido
def saiLiquido(liquido):
    print(f"Nome: {liquido['nome']}")
    print(f"Massa: {liquido['massa']:g} g")
    print(f"Volume: {liquido['volume']:g} mL")
    print(f"Densidade: {liquido['densidade']:g} g/cm³")
def entraMistura(quant_liquidos):
    mistura = []
    for i in range(0, quant_liquidos):
        print(f"\n{i+1}º líquido:")
        mistura.append(entraLiquido())
    return mistura
def saiMistura(mistura):
    for i in range(0, quant_liquidos):
        print(f"\n{i+1}º líquido:")
        saiLiquido(liquido)
        print("\n")
def geraNomeMistura(mistura, quant_liquidos):
    nome_mistura = ""
    for i in range(quant_liquidos):
        nome_mistura += mistura[i]['nome']
        if i<quant_liquidos-1:
            nome_mistura += " + "
    return nome_mistura
def calculaMassaMistura(mistura, quant_liquidos):
    massa_mistura=0
    for liquido in mistura:
        massa_mistura+=liquido['massa']
    return massa_mistura
def calculaVolumeMistura(mistura, quant_liquidos):
    volume_mistura=0
    for liquido in mistura:
        volume_mistura+=liquido['volume']
    return volume_mistura
def calculaDensidadeMistura(mistura, quant_liquidos):
    densidade_mistura = calculaMassaMistura(mistura, quant_liquidos)/calculaVolumeMistura(mistura, quant_liquidos)
    return densidade_mistura
def main():
    while True:
        quant_liquidos=0
        print("\n---------- Mistura de Líquidos ----------\n")
        while(quant_liquidos<2):
            quant_liquidos = int(input("Número de líquidos: "))
            if (quant_liquidos<2):
                print("Mínimo de dois líquidos para criar uma mistura.\n")
        print("\n----- Entrada de líquidos -----")
        mistura = entraMistura(quant_liquidos)
        misturaFinal = {}
        misturaFinal['nome'] = geraNomeMistura(mistura, quant_liquidos)
        misturaFinal['massa'] = calculaMassaMistura(mistura, quant_liquidos)
        misturaFinal['volume'] = calculaVolumeMistura(mistura, quant_liquidos)
        misturaFinal['densidade'] = calculaDensidadeMistura(mistura, quant_liquidos)
        print("\nMistura criada:")
        saiLiquido(misturaFinal)
        opcao = input("\nDigite [S] para sair do programa ou qualquer outra tecla para criar uma nova mistura... ")
        if(opcao=='s' or opcao=='S'):
            break
if __name__ == '__main__':
    main()