#include <stdio.h>
#include <ctype.h> // para aceitar opção em maiúsculo (T, F, D, S...)
int main()
{
    char opcao;
    float forca, deslocamento, trabalho;
    do
    {
        printf("\nDigite [t] para calcular o trabalho (J).");
        printf("\nDigite [f] para calcular a força (N).");
        printf("\nDigite [d] para calcular o deslocamento (m).");
        printf("\nDigite [s] para encerrar o programa.\n");
        printf("\nQual a sua opção? ");
        opcao = tolower(getchar());
        switch(opcao)
        {
            case 't':
            {
                printf("Qual é a força (N)? ");
                scanf("%g", &forca);
                printf("Qual é o deslocamento (m)? ");
                scanf("%g", &deslocamento);
                trabalho = forca * deslocamento;
                printf("\nO trabalho equivale a %g J.\n", trabalho);
                break;
            }
            case 'f':
            {
                printf("Qual é o deslocamento (m)? ");
                scanf("%g", &deslocamento);
                printf("Qual é o trabalho (J)? ");
                scanf("%g", &trabalho);
                forca = trabalho/deslocamento;
                printf("\nA força equivale a %g N.\n", forca);
                break;
            }
            case 'd':
            {
                printf("Qual é a força (N)? ");
                scanf("%g", &forca);
                printf("Qual é o trabalho (J)? ");
                scanf("%g", &trabalho);
                deslocamento = trabalho/forca;
                printf("\nO deslocamento equivale a %g m.\n", deslocamento);
                break;
            }
            case's':
                printf("Programa finalizado!");
                break;
            default:
                printf("Opção inválida!\n");
                break;
        }
        if (opcao!='\n')
            getchar();
    }while(opcao!='s');
}