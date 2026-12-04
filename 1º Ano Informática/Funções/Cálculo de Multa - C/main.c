#include <stdio.h>
#include <stdbool.h>
float calculaConta(float conta, float *multa, int dias, float percDia)
{
    (*multa) += percDia/100 * dias * conta;
    return conta + (*multa);
}
int main()
{
    while (true)
    {
        float vencimento, acrescimo, percentual;
        int atraso, op;
        printf("\nValor da conta: R$ ");
        scanf("%f", &vencimento);
        printf("Dias de atraso: ");
        scanf("%i", &atraso);
        printf("Base de multa: R$ ");
        scanf("%f", &acrescimo);
        printf("Percentual por dia de atraso: ");
        scanf("%f", &percentual);
        printf("\nValor a pagar: R$ %.2f.\n", calculaConta(vencimento, &acrescimo, atraso, percentual)); //Usar '&' para associação a ponteiro
        printf("Multa final: R$ %.2f.\n", acrescimo);
        printf("\nDigite [1] para sair do programa e qualquer outro número para continuar... ");
        scanf("%i", &op);
        if(op=1)
            break;
    }
}