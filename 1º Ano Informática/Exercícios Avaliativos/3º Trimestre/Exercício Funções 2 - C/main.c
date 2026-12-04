/*
Exercício Funções 2 - 3º Trimestre
Alunos: Allefi Peniel Silva Mendes
        Emanuelle Ferraz de Oliveira
        Maria Clara Gomes Cardoso
        Ryanderson Henzyo Souza
        Samuel Miranda de Carvalho
Turma: 1º Ano Informática B
*/

#include <stdio.h>
#include <ctype.h>
#include <string.h>
#include <stdbool.h>
typedef struct liq
{
    char nome[100];
    float volume, densidade, massa;
}Liquido;
void entraLiquido(Liquido *endLiquido)
{
    printf("Nome: ");
    scanf("%[^\n]", endLiquido->nome);
    while (true)
    {
        printf("Volume (mL): ");
        scanf("%f", &endLiquido->volume);
        if (endLiquido->volume>0)
            break;
    }
    while (true)
    {
        printf("Densidade (g/cm³): ");
        scanf("%f%*c", &endLiquido->densidade);
        if (endLiquido->densidade>0)
            break;
    }
    endLiquido->massa = endLiquido->densidade*endLiquido->volume;
}
void saiLiquido(Liquido liquido)
{
    printf("\nNome: %s", liquido.nome);
    printf("\nMassa: %g g", liquido.massa);
    printf("\nVolume: %g mL", liquido.volume);
    printf("\nDensidade: %g g/cm³", liquido.densidade);
}
void entraMistura(Liquido mistura[], int quant_liquidos)
{
    int i;
    for(i=0; i<quant_liquidos; i++)
    {
        printf("\n%dº líquido:\n", i+1);
        entraLiquido(&mistura[i]);
    }
}
void saiMistura(Liquido mistura[], int quant_liquidos)
{
    int i;
    for(i=0; i<quant_liquidos; i++)
    {
        printf("\n%dº líquido:", i+1);
        saiLiquido(mistura[i]);
        printf("\n");
    }
}
void geraNomeMistura(Liquido mistura[], int quant_liquidos, char *nome_mistura)
{
    nome_mistura[0] = '\0';
    int i;
    for (i=0; i<quant_liquidos; i++)
    {
        strcat(nome_mistura, mistura[i].nome);
        if (i<quant_liquidos-1)
            strcat(nome_mistura, " + ");
    }
}
float calculaMassaMistura(Liquido mistura[], int quant_liquidos)
{
    float massa_mistura=0;
    int i;
    for(i=0; i<quant_liquidos; i++)
    {
        massa_mistura+=mistura[i].massa;
    }
    return massa_mistura;
}
float calculaVolumeMistura(Liquido mistura[], int quant_liquidos)
{
    float volume_mistura=0;
    int i;
    for(i=0; i<quant_liquidos; i++)
    {
        volume_mistura+=mistura[i].volume;
    }
    return volume_mistura;
}
float calculaDensidadeMistura(Liquido mistura[], int quant_liquidos)
{
    float densidade_mistura;
    densidade_mistura = calculaMassaMistura(mistura, quant_liquidos)/calculaVolumeMistura(mistura, quant_liquidos);
    return densidade_mistura;
}
int main()
{
    char opcao;
    while (true)
    {
        int quant_liquidos=0;
        printf("\n---------- Mistura de Líquidos ----------\n");
        do
        {
            printf("\nNúmero de líquidos: ");
            scanf("%d", &quant_liquidos);
            if (quant_liquidos<2)
                printf("Mínimo de dois líquidos para criar uma mistura.\n");
        }while(quant_liquidos<2);
        printf("\n----- Entrada de líquidos -----\n");
        Liquido novaMistura[quant_liquidos];
        getchar();
        entraMistura(novaMistura, quant_liquidos);
        char nomeMistura[100];
        geraNomeMistura(novaMistura, quant_liquidos, nomeMistura);
        Liquido misturaFinal;
        strcpy(misturaFinal.nome, nomeMistura);
        misturaFinal.massa = calculaMassaMistura(novaMistura, quant_liquidos);
        misturaFinal.volume = calculaVolumeMistura(novaMistura, quant_liquidos);
        misturaFinal.densidade = calculaDensidadeMistura(novaMistura, quant_liquidos);
        printf("\nMistura criada:");
        saiLiquido(misturaFinal);
        printf("\n\nDigite [S] para sair do programa ou qualquer outra tecla para criar uma nova mistura... ");
        opcao=tolower(getchar());
        if(opcao=='s')
            break;
    }
}