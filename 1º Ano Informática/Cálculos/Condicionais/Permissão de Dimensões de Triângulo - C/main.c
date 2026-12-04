#include <stdio.h>

int main()
{
    float largura, comprimento, altura;
    printf("Largura (cm): ");
    scanf("%g", &largura);
    printf("Comprimento (cm): ");
    scanf("%g", &comprimento);
    printf("Altura (cm): ");
    scanf("%g", &altura);
    if (5<=largura && largura<=10 && 10<=comprimento && comprimento<=15 && 3<=altura && altura<=7)
        printf("Aceito!");
    else
        printf("Recusado!");
}