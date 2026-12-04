#include <stdio.h>
#include <ctype.h> // para aceitar opção em maiúsculo (C, W, S...)
int main()
{
    char opcao;
    float cv, W;
    do
    {
        printf("\nDigite [c] para converter de Cavalo Vapor para Watts (cv --> W).");
        printf("\nDigite [w] para converter de Watts para Cavalo Vapor (W --> cv).");
        printf("\nDigite [s] para encerrar o programa.\n");
        printf("\nQual a sua opção? ");
        opcao = tolower(getchar());
        switch(opcao)
        {
            case 'c':
            {
                printf("\nValor em Cavalo Vapor (cv): ");
                scanf("%g", &cv);
                W = cv*735.4987;
                printf("Isso equivale a %g W.\n", W);
                break;
            }
            case 'w':
            {
                printf("\nValor em Watts (W): ");
                scanf("%g", &W);
                cv = W/735.4987;
                printf("Isso equivale a %g cv.\n", cv);
                break;
            }
            case's':
                printf("Programa finalizado!");
                break;
            default:
                printf("Opção inválida!\n");
        }
        if (opcao!='\n')
            getchar();
    }while(opcao!='s');
}
