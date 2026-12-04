#include <stdio.h>
int mdc(int numero1, int numero2)
{
    int resto;
    while(numero2!=0)
    {
        resto=numero1%numero2;
        numero1 = numero2;
        numero2 = resto;
    }
    return numero1;
}
int mmc(int numero1, int numero2)
{
    return numero1*numero2/mdc(numero1, numero2);
}
int main()
{
    int i, num, valores, mmc_parcial=1, mdc_parcial=0;
    char opcao;
    do
    {
        printf("\n----- MDC e MMC -----\n");
        do
        {
            printf("Quantos valores você deseja calcular o MDC e o MMC? ");
            scanf("%d", &valores);
        }while(valores<2);
        for(i=1; i<=valores; i++)
        {
            printf("Digite o %dº número: ", i);
            scanf("%d", &num);
            mmc_parcial=mmc(mmc_parcial, num);
            mdc_parcial=mdc(mdc_parcial, num);
        }
        printf("\nO MMC desses %d números é %i.\n", valores, mmc_parcial);
        printf("O MDC desses %d números é %i.\n", valores, mdc_parcial);
        getchar();
        printf("\nPressione [Enter] para continuar ou selecione outro caractere para sair...\n");
        opcao = getchar();
    }while(opcao=='\n');
}