#include <stdio.h>
typedef struct atl
{
    char nome[100];
    float massa, altura;
}Atleta;
void entraAtleta(Atleta *endAtleta)
{
    printf("Nome: ");
    scanf("%[^\n]", endAtleta->nome);
    printf("Massa (kg): ");
    scanf("%f", &endAtleta->massa);
    printf("Altura (m): ");
    scanf("%f%*c", &endAtleta->altura);
}
void saiAtleta(Atleta atleta)
{
    printf("\nNome: %s", atleta.nome);
    printf("\nMassa: %.1f kg", atleta.massa);
    printf("\nAltura: %.2f m", atleta.altura);
}
void entraEquipe(Atleta equipe[], int tamanho)
{
    int i;
    for(i=0; i<tamanho; i++)
    {
        printf("\n%dº atleta:\n", i+1);
        entraAtleta(&equipe[i]);
    }
}
void saiEquipe(Atleta equipe[], int tamanho)
{
    int i;
    for(i=0; i<tamanho; i++)
    {
        printf("\n%dº atleta:", i+1);
        saiAtleta(equipe[i]);
        printf("\n");
    }
}
float calculaIMC(Atleta atleta)
{
    return atleta.massa/(atleta.altura*atleta.altura);
}
Atleta encontraMaiorIMC(Atleta equipe[], int tamanho)
{
    Atleta maior = equipe[0];
    int i;
    for(i=1; i<tamanho; i++)
    {
        if(calculaIMC(equipe[i])>calculaIMC(maior))
            maior = equipe[i];
        return maior;
    }
}
int main()
{
    char opcao;
    do
    {
        int tamanho;
        do
        {
            printf("Tamanho da equipe: ");
            scanf("%d", &tamanho);
        }while(tamanho<2);
        Atleta novoTime[tamanho];
        getchar();
        entraEquipe(novoTime, tamanho);
        do
        {
            
            printf("\nMenu:\n");
            printf("Digite [1] para entrar com nova equipe;\n");
            printf("Digite [2] para exibir atletas;\n");
            printf("Digite [3] para encontrar o atleta com o maior IMC;\n");
            printf("Digite [4] para encerrar o programa;\n");
            printf("Qual a sua opcão? ");
            opcao = getchar();
            switch(opcao)
            {
                case '1':
                {
                    printf("\nNova equipe:\n");
                    break;
                }
                case '2':
                {
                    saiEquipe(novoTime, tamanho);
                    break;
                }
                case '3':
                {
                    Atleta maior = encontraMaiorIMC(novoTime, tamanho);
                    printf("\nAtleta com o maior IMC:");
                    saiAtleta(maior);
                    printf("IMC = %.1f kg/m²\n", calculaIMC(maior));
                    break;
                }
                case '4':
                {
                    printf("\nPrograma finalizado!");
                    break;
                }
                default:
                {
                    printf("\nOpcão Inválida!\n");
                }
            }
            if(opcao!='\n')
                getchar();
        }while(opcao!='1' && opcao!='4');
    }while(opcao!='4');
}
