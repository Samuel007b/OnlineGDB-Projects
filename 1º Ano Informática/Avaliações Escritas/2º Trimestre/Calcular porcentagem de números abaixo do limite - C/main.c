// Nota: 4,8/5
#include <stdio.h>
int main()
{
    int d, quantidade;
    float valor, percentual, porcentagem = 0, limite; // * porcentagem = 0
    printf("\n----- Valores limite -----\n");
    printf("\nQual a quantidade de dados? ");
    scanf("%d", &quantidade);
    printf("Qual é o limite? ");
    scanf("%f", &limite);
    percentual = 100/quantidade;
    for (d=1; d<=quantidade; d++)
    {
        printf("%dº dado: ", d);
        scanf("%f", &valor);
        if (valor<limite)
            porcentagem+=percentual;
    }
    printf("\nCerca de %g%% dos dados são menores que o limite.", porcentagem);
} // * esqueci de fechar a chave do int main