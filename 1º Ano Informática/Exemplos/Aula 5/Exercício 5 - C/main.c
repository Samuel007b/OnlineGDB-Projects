#include <stdio.h>

int main()
{
    // Item A
    float saldo_inicial, saldo_final, n1, n2, n3, n4, media_ponderada;
    printf("Qual é o saldo da aplicação (R$)? ");
    scanf("%g", &saldo_inicial);
    saldo_final = saldo_inicial * 1.01;
    printf("O saldo final será de R$ %.2f.\n", saldo_final);
    
    // Item B
    printf("\n1º número: ");
    scanf("%g", &n1);
    printf("2º número: ");
    scanf("%g", &n2);
    printf("3º número: ");
    scanf("%g", &n3);
    printf("4º número: ");
    scanf("%g", &n4);
    media_ponderada = (n1*1 + n2*2 + n3*3 + n4*4)/10;
    printf("A média ponderada destes números é %g.", media_ponderada);
}
