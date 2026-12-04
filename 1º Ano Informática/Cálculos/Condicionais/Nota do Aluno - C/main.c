#include <stdio.h>

int main()
{
    float nota;
    printf("Nota: ");
    scanf("%f", &nota);
    if(nota>=60)
        printf("Aprovado!\n");

    else
    {
        printf("Reprovado!\n");
        printf("Faltou %.1f pontos\n", 60-nota);
    }
}