#include <stdio.h>
#include <ctype.h>
#include <math.h>
#include <string.h>
#include <stdbool.h>
typedef struct cao{
    char nome[100];
    char raca[100];
    float massa;
    float altura;
    float imcc;
}Cachorro;
int main()
{
    int num_caes, i;
    char opcao1, opcao2;
    printf("----- Abrigo: Lar do Caramelo -----\n");
    while(true)
    {
        printf("\nNúmero de cães: ");
        scanf("%d%*c", &num_caes);
        if (num_caes < 2)
            printf("Mínimo de dois cães para ser um abrigo!\n");
        else
            break;
    }
    Cachorro abrigo[num_caes];
    printf("\nEntrada dos cães:\n");
    for (i=0; i<num_caes; i++)
    {
        printf("\n%dº cão:\n", i+1);
        printf("Nome: ");
        scanf("%[^\n]%*c", abrigo[i].nome);
        printf("Raça: ");
        scanf("%[^\n]", abrigo[i].raca);
        printf("Massa (kg): ");
        scanf("%f", &abrigo[i].massa);
        printf("Distância da nuca à pata traseira (m): ");
        scanf("%f%*c", &abrigo[i].altura);
        abrigo[i].imcc = abrigo[i].massa / pow(abrigo[i].altura, 2);
    }
    bool achei = false;
    char procurado[100];
    printf("\nNome procurado: ");
    scanf("%[^\n]%*c", procurado);
    printf("\nResultado da busca:\n");
    for(i=0; i<num_caes && !achei; i++)
    {
        if(strcmp(abrigo[i].nome, procurado))
        {
            
            do
            {
                printf("\n%dº cão:\n", i+1);
                printf("Nome = %s.\n", abrigo[i].nome);
                printf("Raça = %s.\n", abrigo[i].raca);
                printf("Esse é o cachorro desejado ([s] para sim e [n] para não)? ");
                opcao1 = tolower(getchar());
                switch(opcao1)
                {
                    case 's':
                        {
                            achei = true;
                            getchar();
                            printf("\nDeseja alterar algum dado ([s] para sim e [n] para não)? ");
                            opcao2 = tolower(getchar());
                            switch(opcao2)
                            {
                                case 's':
                                {
                                    printf("Qual a nova massa (kg): ");
                                    scanf("%f", &abrigo[i].massa);
                                    printf("Qual a nova distância da nuca à pata traseira (m): ");
                                    scanf("%f", &abrigo[i].altura);
                                    printf("O novo IMCC do cachorro é igual a %g kg/m².\n", abrigo[i].imcc);
                                    if (abrigo[i].imcc>=24)
                                        printf("O cachorro está acima do peso.\n");
                                    else if (abrigo[i].imcc>=20)
                                        printf("O cachorro está com o peso ideal.\n");
                                    else
                                        printf("O cachorro está abaixo do peso.\n");
                                    break;
                                }
                                case 'n':
                                {
                                    printf("O IMCC do cachorro é igual a %g kg/m².\n", abrigo[i].imcc);
                                    if (abrigo[i].imcc>=24)
                                        printf("O cachorro está acima do peso.\n");
                                    else if (abrigo[i].imcc>=20)
                                        printf("O cachorro está com o peso ideal.\n");
                                    else
                                        printf("O cachorro está abaixo do peso.\n");
                                    break;
                                }
                                default:
                                    printf("Opcão Inválida!\n");
                            }
                            if (opcao2!='\n')
                                getchar();
                            break;
                        }
                    case 'n':
                        {
                            printf("Próximo cachorro:\n");
                            break;
                        }
                    default:
                        printf("Opcão Inválida!\n");
                }
                if (opcao1!='\n')
                    getchar();
            }while(opcao1!='s' && opcao1!='n');
        }
    }
    if (!achei)
        printf("\nCão não encontrado!\n");
}