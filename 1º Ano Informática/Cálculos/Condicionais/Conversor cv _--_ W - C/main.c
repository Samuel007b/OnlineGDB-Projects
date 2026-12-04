#include <stdio.h>

int main()
{
    float cv, W;
    int opcao;
    printf("Digite [1] para converter de Cavalo Vapor para Watts (cv --> W).");
    printf("\nDigite [2] para converter de Watts para Cavalo Vapor (W --> cv).");
    printf("\nDigite outro caractere para encerrar o programa.\n");
    printf("\nQual a sua opção? ");
    scanf("%d", &opcao);
    if (opcao==1)
    {
        printf("\nValor em Cavalo Vapor (cv): ");
        scanf("%g", &cv);
        W = cv*735.4987;
        printf("Isso equivale a %g W.", W);
    }
    else if (opcao==2)
    {
        printf("\nValor em Watts (W): ");
        scanf("%g", &W);
        cv = W/735.4987;
        printf("Isso equivale a %g cv.", cv);
    }
    else
        printf("Programa finalizado!");
}
