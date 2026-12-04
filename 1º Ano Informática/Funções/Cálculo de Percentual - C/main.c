#include <stdio.h>
float percentual(float a, float b)
{
    return (a/b)*100;
}
int main()
{
    float parcela, todo;
    char opcao;
    do
    {
        printf("\n----- Percentual -----");
        printf("\nDigite o valor da parcela (parte do todo): ");
        scanf("%g", &parcela);
        printf("Digite o valor do todo: ");
        scanf("%g", &todo);
        printf("A parcela equivale a %.2f%% do todo.\n", percentual(parcela, todo));
        getchar();
        printf("\nPressione [Enter] para continuar ou selecione outro caractere para sair...\n");
        opcao = getchar();
    }while(opcao=='\n');
}