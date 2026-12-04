// Nota: 4/4
#include <stdio.h>
#include <ctype.h>
int main()
{
    char opcao;
    float mb, kb;
    do
    {
        printf("\n----- Megabit e Kilobyte -----\n");
        printf("Digite [M] para converter de KB para Mb;\n");
        printf("Digite [K] para converter de Mb para KB;\n");
        printf("Digite [S] para encerrar o programa.\n");
        printf("Qual a sua opção? ");
        opcao = tolower(getchar());
        switch (opcao)
        {
            case 'm':
            {
                printf("\nValor em KB: ");
                scanf("%g", &kb);
                mb = kb / 128;
                printf("Isso equivale a %g Mb.\n", mb);
                break;
            }
            case 'k':
            {
                printf("\nValor em Mb: ");
                scanf("%g", &mb);
                kb = mb * 128;
                printf("Isso equivale a %g KB.\n", kb);
                break;
            }
            case 's':
            {
                printf("\nPrograma finalizado!");
                break;
            }
            default:
            {
                printf("\nOpção Inválida!\n");
                break;
            }
        }
        if (opcao!='\n')
            getchar();
    }while(opcao!='s');
}
