#include <stdio.h>
int calculaMMC(int numero1, int numero2)
{
    int mmc = 1, fator = 2;
    while((fator<=numero1)||(fator<=numero2))
    {
        if((numero1%fator)&&(numero2%fator))
            fator++;
        else
        {
            if(numero1%fator==0)
                numero1 = numero1/fator;
            if(numero2%fator==0)
                numero2 = numero2/fator;
            mmc = mmc * fator;
        }
    }
    return mmc;
}
int main()
{
    int num1, num2;
    char opcao;
    do
    {
        printf("--- Mínimo Múltiplo Comum ---\n");
        printf("Digite o primeiro número: ");
        scanf("%i", &num1);
        printf("Digite o segundo número: ");
        scanf("%i", &num2);
        printf("O M.M.C. é %i.\n", calculaMMC(num1, num2));
        getchar();
        printf("Pressione [Enter] para continuar ou selecione outro caractere para sair...\n");
        opcao = getchar();
    }while(opcao=='\n');
}