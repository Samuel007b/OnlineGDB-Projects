#include <stdio.h>

int main()
{
    int numero;
    printf("----- Par ou ímpar? -----\n");
    printf("Digite um número inteiro: ");
    scanf("%i", &numero);
    if(numero%2==1)
    printf("%i é ímpar\n", numero);
    else
    printf("%i é par\n", numero);
}
