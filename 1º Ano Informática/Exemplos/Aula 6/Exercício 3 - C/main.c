#include <stdio.h>
#include <ctype.h>

int main()
{
    char opcao;
    float numerador = 0, denominador = 0, valor, peso;
    int conta = 0;
    
    do
    {
        printf("\n---- Média Ponderada -----\n");
        printf("%dº peso: ", ++conta);
        scanf("%f", &peso);
        printf("%dº valor: ", conta);
        scanf("%f%*c", &valor);
        numerador+=peso*valor;
        denominador+= peso;
        
        do
        {
            printf("Novo valor e peso [s/n]? ");
            opcao = getchar();
            if(opcao!='\n')
                getchar();
        }while(opcao!='s'&&opcao!='n');
    }while(opcao!='n');
    printf("\nA média ponderada = %g.\n", numerador/denominador);
}